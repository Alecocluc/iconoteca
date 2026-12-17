package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Bell: ImageVector
    get() {
        if (_Bell != null) {
            return _Bell!!
        }
        _Bell = ImageVector.Builder(
            name = "Bell",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(218.35f, 178f)
                curveTo(212.58f, 168f, 204f, 140.13f, 204f, 104f)
                arcToRelative(76f, 76f, 0f, true, false, -152f, 0f)
                curveToRelative(0f, 36.13f, -8.59f, 64f, -14.36f, 73.95f)
                arcTo(12f, 12f, 0f, false, false, 48f, 196f)
                horizontalLineTo(92.23f)
                arcToRelative(36f, 36f, 0f, false, false, 71.54f, 0f)
                horizontalLineTo(208f)
                arcTo(12f, 12f, 0f, false, false, 218.35f, 178f)
                close()
                moveTo(128f, 220f)
                arcToRelative(28f, 28f, 0f, false, true, -27.71f, -24f)
                horizontalLineToRelative(55.42f)
                arcTo(28f, 28f, 0f, false, true, 128f, 220f)
                close()
                moveToRelative(83.45f, -34f)
                arcToRelative(3.91f, 3.91f, 0f, false, true, -3.44f, 2f)
                horizontalLineTo(48f)
                arcToRelative(3.91f, 3.91f, 0f, false, true, -3.44f, -2f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -4f)
                curveTo(52f, 169.17f, 60f, 139.32f, 60f, 104f)
                arcToRelative(68f, 68f, 0f, true, true, 136f, 0f)
                curveToRelative(0f, 35.31f, 8f, 65.17f, 15.44f, 78f)
                arcTo(4f, 4f, 0f, false, true, 211.45f, 186f)
                close()
            }
        }.build()
        return _Bell!!
    }

@Suppress("ObjectPropertyName")
private var _Bell: ImageVector? = null
