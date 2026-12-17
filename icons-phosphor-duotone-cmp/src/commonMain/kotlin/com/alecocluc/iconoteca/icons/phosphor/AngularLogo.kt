package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.AngularLogo: ImageVector
    get() {
        if (_AngularLogo != null) {
            return _AngularLogo!!
        }
        _AngularLogo = ImageVector.Builder(
            name = "AngularLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 72f)
                lineTo(208f, 192f)
                lineToRelative(-80f, 40f)
                lineTo(48f, 192f)
                lineTo(32f, 72f)
                lineToRelative(96f, -40f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(227.08f, 64.62f)
                lineToRelative(-96f, -40f)
                arcToRelative(7.93f, 7.93f, 0f, false, false, -6.16f, 0f)
                lineToRelative(-96f, 40f)
                arcToRelative(8f, 8f, 0f, false, false, -4.85f, 8.44f)
                lineToRelative(16f, 120f)
                arcToRelative(8f, 8f, 0f, false, false, 4.35f, 6.1f)
                lineToRelative(80f, 40f)
                arcToRelative(8f, 8f, 0f, false, false, 7.16f, 0f)
                lineToRelative(80f, -40f)
                arcToRelative(8f, 8f, 0f, false, false, 4.35f, -6.1f)
                lineToRelative(16f, -120f)
                arcTo(8f, 8f, 0f, false, false, 227.08f, 64.62f)
                close()
                moveTo(200.63f, 186.74f)
                lineTo(128f, 223.06f)
                lineTo(55.37f, 186.74f)
                lineTo(40.74f, 77f)
                lineTo(128f, 40.67f)
                lineTo(215.26f, 77f)
                close()
                moveTo(121f, 84.12f)
                lineToRelative(-40f, 72f)
                arcToRelative(8f, 8f, 0f, true, false, 14f, 7.76f)
                lineTo(106f, 144f)
                horizontalLineTo(150f)
                lineToRelative(11f, 19.88f)
                arcToRelative(8f, 8f, 0f, true, false, 14f, -7.76f)
                lineToRelative(-40f, -72f)
                arcToRelative(8f, 8f, 0f, false, false, -14f, 0f)
                close()
                moveTo(141.07f, 128f)
                horizontalLineTo(114.93f)
                lineTo(128f, 104.47f)
                close()
            }
        }.build()
        return _AngularLogo!!
    }

@Suppress("ObjectPropertyName")
private var _AngularLogo: ImageVector? = null
