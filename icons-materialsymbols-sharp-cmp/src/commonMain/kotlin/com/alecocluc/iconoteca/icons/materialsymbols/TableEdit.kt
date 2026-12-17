package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.TableEdit: ImageVector
    get() {
        if (_TableEdit != null) {
            return _TableEdit!!
        }
        _TableEdit = ImageVector.Builder(
            name = "TableEdit",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 530f)
                lineTo(450f, 530f)
                lineTo(450f, 340f)
                lineTo(180f, 340f)
                lineTo(180f, 530f)
                close()
                moveTo(180f, 280f)
                lineTo(780f, 280f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 280f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 400f)
                lineTo(780f, 400f)
                lineTo(649f, 530f)
                lineTo(450f, 727.62f)
                lineTo(450f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(450f, 780f)
                lineTo(450f, 590f)
                lineTo(180f, 590f)
                lineTo(180f, 780f)
                close()
                moveTo(510f, 530f)
                lineTo(649f, 530f)
                lineTo(780f, 400f)
                lineTo(780f, 340f)
                lineTo(510f, 340f)
                lineTo(510f, 530f)
                close()
                moveTo(520f, 880f)
                lineTo(520f, 757f)
                lineTo(783f, 495f)
                lineTo(905f, 617f)
                lineTo(643f, 880f)
                lineTo(520f, 880f)
                close()
                moveTo(820f, 617f)
                lineTo(783f, 580f)
                lineTo(820f, 617f)
                close()
                moveTo(580f, 820f)
                lineTo(618f, 820f)
                lineTo(739f, 698f)
                lineTo(702f, 661f)
                lineTo(580f, 782f)
                lineTo(580f, 820f)
                close()
                moveTo(721f, 679f)
                lineTo(702f, 661f)
                lineTo(739f, 698f)
                lineTo(721f, 679f)
                close()
            }
        }.build()
        return _TableEdit!!
    }

@Suppress("ObjectPropertyName")
private var _TableEdit: ImageVector? = null
