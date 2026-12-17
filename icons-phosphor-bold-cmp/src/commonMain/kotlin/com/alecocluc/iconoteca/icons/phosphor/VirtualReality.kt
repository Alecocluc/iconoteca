package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.VirtualReality: ImageVector
    get() {
        if (_VirtualReality != null) {
            return _VirtualReality!!
        }
        _VirtualReality = ImageVector.Builder(
            name = "VirtualReality",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(123.12f, 100.52f)
                lineToRelative(-26f, 64f)
                arcToRelative(12f, 12f, 0f, false, true, -22.24f, 0f)
                lineToRelative(-26f, -64f)
                arcToRelative(12f, 12f, 0f, false, true, 22.24f, -9f)
                lineTo(86f, 128.12f)
                lineToRelative(14.88f, -36.64f)
                arcToRelative(12f, 12f, 0f, false, true, 22.24f, 9f)
                close()
                moveTo(256f, 128f)
                arcToRelative(84.09f, 84.09f, 0f, false, true, -84f, 84f)
                horizontalLineTo(84f)
                arcTo(84f, 84f, 0f, false, true, 84f, 44f)
                horizontalLineToRelative(88f)
                arcTo(84.09f, 84.09f, 0f, false, true, 256f, 128f)
                close()
                moveToRelative(-24f, 0f)
                arcToRelative(60.07f, 60.07f, 0f, false, false, -60f, -60f)
                horizontalLineTo(84f)
                arcToRelative(60f, 60f, 0f, false, false, 0f, 120f)
                horizontalLineToRelative(88f)
                arcTo(60.07f, 60.07f, 0f, false, false, 232f, 128f)
                close()
                moveToRelative(-42f, 11.24f)
                lineToRelative(8.46f, 14.81f)
                arcTo(12f, 12f, 0f, true, true, 177.58f, 166f)
                lineTo(167.32f, 148f)
                horizontalLineTo(160f)
                verticalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineToRelative(20f)
                arcToRelative(32f, 32f, 0f, false, true, 22f, 55.24f)
                close()
                moveTo(160f, 124f)
                horizontalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineToRelative(-8f)
                close()
            }
        }.build()
        return _VirtualReality!!
    }

@Suppress("ObjectPropertyName")
private var _VirtualReality: ImageVector? = null
