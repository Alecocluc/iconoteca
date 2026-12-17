package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.StarOfDavid: ImageVector
    get() {
        if (_StarOfDavid != null) {
            return _StarOfDavid!!
        }
        _StarOfDavid = ImageVector.Builder(
            name = "StarOfDavid",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(198.91f, 128f)
                lineToRelative(30.3f, -53f)
                arcTo(6f, 6f, 0f, false, false, 224f, 66f)
                horizontalLineTo(163.49f)
                lineTo(133.21f, 13f)
                arcToRelative(6f, 6f, 0f, false, false, -10.42f, 0f)
                lineTo(92.5f, 66f)
                horizontalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, false, -5.21f, 9f)
                lineToRelative(30.28f, 53f)
                lineTo(26.79f, 181f)
                arcTo(6f, 6f, 0f, false, false, 32f, 190f)
                horizontalLineTo(92.5f)
                lineToRelative(30.29f, 53f)
                arcToRelative(6f, 6f, 0f, false, false, 10.42f, 0f)
                lineToRelative(30.28f, -53f)
                horizontalLineTo(224f)
                arcToRelative(6f, 6f, 0f, false, false, 5.21f, -9f)
                close()
                moveToRelative(14.75f, -50f)
                lineTo(192f, 115.91f)
                lineTo(170.34f, 78f)
                close()
                moveToRelative(-28.57f, 50f)
                lineToRelative(-28.56f, 50f)
                lineToRelative(-57.07f, 0f)
                lineTo(70.9f, 128f)
                lineTo(99.46f, 78f)
                lineToRelative(57.07f, 0f)
                close()
                moveTo(128f, 28.09f)
                lineTo(149.67f, 66f)
                horizontalLineTo(106.32f)
                close()
                moveTo(42.34f, 78f)
                horizontalLineToRelative(43.3f)
                lineTo(64f, 115.91f)
                close()
                moveToRelative(0f, 99.92f)
                lineTo(64f, 140.09f)
                lineTo(85.64f, 178f)
                close()
                moveTo(128f, 227.91f)
                lineTo(106.32f, 190f)
                horizontalLineToRelative(43.35f)
                close()
                moveTo(170.34f, 178f)
                lineTo(192f, 140.09f)
                lineTo(213.66f, 178f)
                close()
            }
        }.build()
        return _StarOfDavid!!
    }

@Suppress("ObjectPropertyName")
private var _StarOfDavid: ImageVector? = null
