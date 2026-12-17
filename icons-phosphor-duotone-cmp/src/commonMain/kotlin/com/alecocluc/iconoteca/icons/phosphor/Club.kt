package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Club: ImageVector
    get() {
        if (_Club != null) {
            return _Club!!
        }
        _Club = ImageVector.Builder(
            name = "Club",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(232f, 144f)
                arcToRelative(48f, 48f, 0f, false, true, -88.07f, 26.44f)
                lineTo(160f, 224f)
                horizontalLineTo(96f)
                lineToRelative(16.07f, -53.56f)
                arcToRelative(48f, 48f, 0f, true, true, -23.9f, -71.65f)
                arcToRelative(48f, 48f, 0f, true, true, 79.66f, 0f)
                arcTo(48f, 48f, 0f, false, true, 232f, 144f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(184f, 88f)
                curveToRelative(-0.78f, 0f, -1.56f, 0f, -2.33f, 0f)
                arcToRelative(56f, 56f, 0f, true, false, -107.34f, 0f)
                curveToRelative(-0.78f, 0f, -1.55f, 0f, -2.33f, 0f)
                arcTo(56f, 56f, 0f, true, false, 96.54f, 194.35f)
                lineToRelative(-8.2f, 27.35f)
                arcTo(8f, 8f, 0f, false, false, 96f, 232f)
                horizontalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, false, 7.66f, -10.3f)
                lineToRelative(-8.2f, -27.35f)
                arcTo(56f, 56f, 0f, true, false, 184f, 88f)
                close()
                moveToRelative(0f, 96f)
                arcToRelative(40f, 40f, 0f, false, true, -33.4f, -18f)
                arcToRelative(8f, 8f, 0f, false, false, -14.33f, 6.71f)
                lineToRelative(13f, 43.26f)
                horizontalLineToRelative(-42.5f)
                lineToRelative(13f, -43.26f)
                arcTo(8f, 8f, 0f, false, false, 105.4f, 166f)
                arcToRelative(40f, 40f, 0f, true, true, -19.93f, -59.71f)
                arcToRelative(8f, 8f, 0f, false, false, 9.33f, -12f)
                arcToRelative(40f, 40f, 0f, true, true, 66.4f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, 9.33f, 12f)
                arcTo(40f, 40f, 0f, true, true, 184f, 184f)
                close()
            }
        }.build()
        return _Club!!
    }

@Suppress("ObjectPropertyName")
private var _Club: ImageVector? = null
