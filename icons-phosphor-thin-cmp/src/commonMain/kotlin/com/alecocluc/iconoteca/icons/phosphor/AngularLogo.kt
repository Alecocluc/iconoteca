package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.AngularLogo: ImageVector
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
            ) {
                moveTo(225.54f, 68.31f)
                lineToRelative(-96f, -40f)
                arcToRelative(4f, 4f, 0f, false, false, -3.08f, 0f)
                lineToRelative(-96f, 40f)
                arcTo(4f, 4f, 0f, false, false, 28f, 72.53f)
                lineToRelative(16f, 120f)
                arcToRelative(4f, 4f, 0f, false, false, 2.17f, 3.05f)
                lineToRelative(80f, 40f)
                arcToRelative(4f, 4f, 0f, false, false, 3.58f, 0f)
                lineToRelative(80f, -40f)
                arcToRelative(4f, 4f, 0f, false, false, 2.17f, -3.05f)
                lineToRelative(16f, -120f)
                arcTo(4f, 4f, 0f, false, false, 225.54f, 68.31f)
                close()
                moveTo(204.32f, 189.37f)
                lineTo(128f, 227.53f)
                lineTo(51.68f, 189.37f)
                lineTo(36.37f, 74.51f)
                lineTo(128f, 36.33f)
                lineToRelative(91.63f, 38.18f)
                close()
                moveTo(124.5f, 86.06f)
                lineToRelative(-40f, 72f)
                arcToRelative(4f, 4f, 0f, true, false, 7f, 3.88f)
                lineTo(103.69f, 140f)
                horizontalLineToRelative(48.62f)
                lineToRelative(12.19f, 21.94f)
                arcToRelative(4f, 4f, 0f, true, false, 7f, -3.88f)
                lineToRelative(-40f, -72f)
                arcToRelative(4f, 4f, 0f, false, false, -7f, 0f)
                close()
                moveTo(147.87f, 132f)
                horizontalLineTo(108.13f)
                lineTo(128f, 96.24f)
                close()
            }
        }.build()
        return _AngularLogo!!
    }

@Suppress("ObjectPropertyName")
private var _AngularLogo: ImageVector? = null
