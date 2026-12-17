package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.HardDrive2: ImageVector
    get() {
        if (_HardDrive2 != null) {
            return _HardDrive2!!
        }
        _HardDrive2 = ImageVector.Builder(
            name = "HardDrive2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(540f, 760f)
                quadTo(557f, 760f, 568.5f, 748.5f)
                quadTo(580f, 737f, 580f, 720f)
                quadTo(580f, 703f, 568.5f, 691.5f)
                quadTo(557f, 680f, 540f, 680f)
                quadTo(523f, 680f, 511.5f, 691.5f)
                quadTo(500f, 703f, 500f, 720f)
                quadTo(500f, 737f, 511.5f, 748.5f)
                quadTo(523f, 760f, 540f, 760f)
                close()
                moveTo(680f, 760f)
                quadTo(697f, 760f, 708.5f, 748.5f)
                quadTo(720f, 737f, 720f, 720f)
                quadTo(720f, 703f, 708.5f, 691.5f)
                quadTo(697f, 680f, 680f, 680f)
                quadTo(663f, 680f, 651.5f, 691.5f)
                quadTo(640f, 703f, 640f, 720f)
                quadTo(640f, 737f, 651.5f, 748.5f)
                quadTo(663f, 760f, 680f, 760f)
                close()
                moveTo(120f, 530f)
                lineTo(120f, 140f)
                quadTo(120f, 116f, 138f, 98f)
                quadTo(156f, 80f, 180f, 80f)
                lineTo(780f, 80f)
                quadTo(804f, 80f, 822f, 98f)
                quadTo(840f, 116f, 840f, 140f)
                lineTo(840f, 530f)
                lineTo(780f, 530f)
                lineTo(780f, 140f)
                lineTo(180f, 140f)
                lineTo(180f, 530f)
                lineTo(120f, 530f)
                close()
                moveTo(180f, 590f)
                lineTo(180f, 820f)
                lineTo(780f, 820f)
                lineTo(780f, 590f)
                lineTo(180f, 590f)
                close()
                moveTo(180f, 880f)
                quadTo(156f, 880f, 138f, 862f)
                quadTo(120f, 844f, 120f, 820f)
                lineTo(120f, 530f)
                lineTo(840f, 530f)
                lineTo(840f, 820f)
                quadTo(840f, 844f, 822f, 862f)
                quadTo(804f, 880f, 780f, 880f)
                lineTo(180f, 880f)
                close()
                moveTo(180f, 530f)
                lineTo(780f, 530f)
                lineTo(180f, 530f)
                close()
                moveTo(180f, 590f)
                lineTo(780f, 590f)
                lineTo(180f, 590f)
                close()
            }
        }.build()
        return _HardDrive2!!
    }

@Suppress("ObjectPropertyName")
private var _HardDrive2: ImageVector? = null
