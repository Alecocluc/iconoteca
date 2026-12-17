package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Balloon: ImageVector
    get() {
        if (_Balloon != null) {
            return _Balloon!!
        }
        _Balloon = ImageVector.Builder(
            name = "Balloon",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 18f)
                arcToRelative(86.1f, 86.1f, 0f, false, false, -86f, 86f)
                curveToRelative(0f, 23f, 9.24f, 48.52f, 24.71f, 68.27f)
                curveToRelative(12.37f, 15.79f, 27.23f, 26.42f, 43.05f, 31.07f)
                lineToRelative(-11.27f, 26.3f)
                arcTo(6f, 6f, 0f, false, false, 104f, 238f)
                horizontalLineToRelative(48f)
                arcToRelative(6f, 6f, 0f, false, false, 5.51f, -8.36f)
                lineToRelative(-11.27f, -26.3f)
                curveToRelative(15.82f, -4.65f, 30.68f, -15.28f, 43f, -31.07f)
                curveTo(204.76f, 152.52f, 214f, 127f, 214f, 104f)
                arcTo(86.1f, 86.1f, 0f, false, false, 128f, 18f)
                close()
                moveTo(112.17f, 204f)
                lineToRelative(0.58f, 0.14f)
                arcToRelative(2.05f, 2.05f, 0f, false, true, -0.58f, -0.14f)
                close()
                moveToRelative(30.73f, 22f)
                horizontalLineTo(113.1f)
                lineToRelative(8.7f, -20.31f)
                arcToRelative(62.15f, 62.15f, 0f, false, false, 12.4f, 0f)
                close()
                moveTo(128f, 194f)
                curveToRelative(-33.52f, 0f, -74f, -40.15f, -74f, -90f)
                arcToRelative(74f, 74f, 0f, false, true, 148f, 0f)
                curveTo(202f, 153.85f, 161.52f, 194f, 128f, 194f)
                close()
                moveToRelative(49f, -92.08f)
                arcToRelative(6.74f, 6.74f, 0f, false, true, -1f, 0.08f)
                arcToRelative(6f, 6f, 0f, false, true, -5.91f, -5f)
                arcTo(43.29f, 43.29f, 0f, false, false, 135f, 61.92f)
                arcToRelative(6f, 6f, 0f, true, true, 2f, -11.84f)
                arcTo(55.48f, 55.48f, 0f, false, true, 181.92f, 95f)
                arcTo(6f, 6f, 0f, false, true, 177f, 101.92f)
                close()
            }
        }.build()
        return _Balloon!!
    }

@Suppress("ObjectPropertyName")
private var _Balloon: ImageVector? = null
