package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.AngularLogo: ImageVector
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
                moveTo(228.61f, 60.92f)
                lineToRelative(-96f, -40f)
                arcToRelative(12f, 12f, 0f, false, false, -9.24f, 0f)
                lineToRelative(-96f, 40f)
                arcToRelative(12f, 12f, 0f, false, false, -7.28f, 12.67f)
                lineToRelative(16f, 120f)
                arcToRelative(12f, 12f, 0f, false, false, 6.52f, 9.14f)
                lineToRelative(80f, 40f)
                arcToRelative(12f, 12f, 0f, false, false, 10.74f, 0f)
                lineToRelative(80f, -40f)
                arcToRelative(12f, 12f, 0f, false, false, 6.52f, -9.14f)
                lineToRelative(16f, -120f)
                arcTo(12f, 12f, 0f, false, false, 228.61f, 60.92f)
                close()
                moveTo(197f, 184.11f)
                lineTo(128f, 218.58f)
                lineTo(59.05f, 184.11f)
                lineTo(45.11f, 79.54f)
                lineTo(128f, 45f)
                lineToRelative(82.89f, 34.54f)
                close()
                moveTo(117.51f, 82.17f)
                lineToRelative(-40f, 72f)
                arcToRelative(12f, 12f, 0f, true, false, 21f, 11.66f)
                lineTo(106.17f, 152f)
                horizontalLineToRelative(43.66f)
                lineToRelative(7.68f, 13.83f)
                arcToRelative(12f, 12f, 0f, true, false, 21f, -11.66f)
                lineToRelative(-40f, -72f)
                arcToRelative(12f, 12f, 0f, false, false, -21f, 0f)
                close()
                moveToRelative(2f, 45.83f)
                lineTo(128f, 112.71f)
                lineTo(136.49f, 128f)
                close()
            }
        }.build()
        return _AngularLogo!!
    }

@Suppress("ObjectPropertyName")
private var _AngularLogo: ImageVector? = null
