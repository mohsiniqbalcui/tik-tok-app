package com.cybexo.vidyouapp.model.common;

import android.os.Parcel;
import android.os.Parcelable;

import com.cybexo.vidyouapp.model.tags.Tags;
import com.cybexo.vidyouapp.model.user.User;

import java.io.Serializable;
import java.util.ArrayList;

public class VideoModelPar implements Parcelable {
    private Integer id;
    private Integer user_id;
    private String video_url;
    private String song_id;
    private String video_thumbnail;
    private String description;
    private ArrayList<Tags> tagsOnVideo;
    private Integer privacy;
    private Integer allow_comments;
    private Integer allow_duet_and_read;
    private Integer is_like_by_user =0;
    private Integer total_likes;
    private Integer total_shares;
    private Integer total_comments;
    private User user;

    protected VideoModelPar(Parcel in) {
        if (in.readByte() == 0) {
            id = null;
        } else {
            id = in.readInt();
        }
        if (in.readByte() == 0) {
            user_id = null;
        } else {
            user_id = in.readInt();
        }
        video_url = in.readString();
        song_id = in.readString();
        video_thumbnail = in.readString();
        description = in.readString();
        if (in.readByte() == 0) {
            privacy = null;
        } else {
            privacy = in.readInt();
        }
        if (in.readByte() == 0) {
            allow_comments = null;
        } else {
            allow_comments = in.readInt();
        }
        if (in.readByte() == 0) {
            allow_duet_and_read = null;
        } else {
            allow_duet_and_read = in.readInt();
        }
        if (in.readByte() == 0) {
            is_like_by_user = null;
        } else {
            is_like_by_user = in.readInt();
        }
        if (in.readByte() == 0) {
            total_likes = null;
        } else {
            total_likes = in.readInt();
        }
        if (in.readByte() == 0) {
            total_shares = null;
        } else {
            total_shares = in.readInt();
        }
        if (in.readByte() == 0) {
            total_comments = null;
        } else {
            total_comments = in.readInt();
        }
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        if (id == null) {
            dest.writeByte((byte) 0);
        } else {
            dest.writeByte((byte) 1);
            dest.writeInt(id);
        }
        if (user_id == null) {
            dest.writeByte((byte) 0);
        } else {
            dest.writeByte((byte) 1);
            dest.writeInt(user_id);
        }
        dest.writeString(video_url);
        dest.writeString(song_id);
        dest.writeString(video_thumbnail);
        dest.writeString(description);
        if (privacy == null) {
            dest.writeByte((byte) 0);
        } else {
            dest.writeByte((byte) 1);
            dest.writeInt(privacy);
        }
        if (allow_comments == null) {
            dest.writeByte((byte) 0);
        } else {
            dest.writeByte((byte) 1);
            dest.writeInt(allow_comments);
        }
        if (allow_duet_and_read == null) {
            dest.writeByte((byte) 0);
        } else {
            dest.writeByte((byte) 1);
            dest.writeInt(allow_duet_and_read);
        }
        if (is_like_by_user == null) {
            dest.writeByte((byte) 0);
        } else {
            dest.writeByte((byte) 1);
            dest.writeInt(is_like_by_user);
        }
        if (total_likes == null) {
            dest.writeByte((byte) 0);
        } else {
            dest.writeByte((byte) 1);
            dest.writeInt(total_likes);
        }
        if (total_shares == null) {
            dest.writeByte((byte) 0);
        } else {
            dest.writeByte((byte) 1);
            dest.writeInt(total_shares);
        }
        if (total_comments == null) {
            dest.writeByte((byte) 0);
        } else {
            dest.writeByte((byte) 1);
            dest.writeInt(total_comments);
        }
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public static final Creator<VideoModelPar> CREATOR = new Creator<VideoModelPar>() {
        @Override
        public VideoModelPar createFromParcel(Parcel in) {
            return new VideoModelPar(in);
        }

        @Override
        public VideoModelPar[] newArray(int size) {
            return new VideoModelPar[size];
        }
    };

    public Integer getTotal_shares() {
        return total_shares;
    }

    public void setTotal_shares(Integer total_shares) {
        this.total_shares = total_shares;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getUser_id() {
        return user_id;
    }

    public void setUser_id(Integer user_id) {
        this.user_id = user_id;
    }

    public String getVideo_url() {
        return video_url;
    }

    public void setVideo_url(String video_url) {
        this.video_url = video_url;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }


    public String getSong_id() {
        return song_id;
    }

    public void setSong_id(String song_id) {
        this.song_id = song_id;
    }

    public Integer getPrivacy() {
        return privacy;
    }

    public void setPrivacy(Integer privacy) {
        this.privacy = privacy;
    }

    public Integer getAllow_comments() {
        return allow_comments;
    }

    public void setAllow_comments(Integer allow_comments) {
        this.allow_comments = allow_comments;
    }

    public Integer getAllow_duet_and_read() {
        return allow_duet_and_read;
    }

    public void setAllow_duet_and_read(Integer allow_duet_and_read) {
        this.allow_duet_and_read = allow_duet_and_read;
    }

    public Integer getIs_like_by_user() {
        return is_like_by_user;
    }

    public void setIs_like_by_user(Integer is_like_by_user) {
        this.is_like_by_user = is_like_by_user;
    }

    public Integer getTotal_likes() {
        return total_likes;
    }

    public void setTotal_likes(Integer total_likes) {
        this.total_likes = total_likes;
    }

    public Integer getTotal_comments() {
        return total_comments;
    }

    public void setTotal_comments(Integer total_comments) {
        this.total_comments = total_comments;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public ArrayList<Tags> getTagsOnVideo() {
        return tagsOnVideo;
    }

    public void setTagsOnVideo(ArrayList<Tags> tagsOnVideo) {
        this.tagsOnVideo = tagsOnVideo;
    }

    public String getVideo_thumbnail() {
        return video_thumbnail;
    }

    public void setVideo_thumbnail(String video_thumbnail) {
        this.video_thumbnail = video_thumbnail;
    }

}
