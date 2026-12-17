package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Eye: ImageVector
    get() {
        if (_Eye != null) {
            return _Eye!!
        }
        _Eye = ImageVector.Builder(
            name = "Eye",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(243.66f, 126.38f)
                curveToRelative(-0.34f, -0.76f, -8.52f, -18.89f, -26.83f, -37.2f)
                curveTo(199.87f, 72.22f, 170.7f, 52f, 128f, 52f)
                reflectiveCurveTo(56.13f, 72.22f, 39.17f, 89.18f)
                curveToRelative(-18.31f, 18.31f, -26.49f, 36.44f, -26.83f, 37.2f)
                arcToRelative(4.08f, 4.08f, 0f, false, false, 0f, 3.25f)
                curveToRelative(0.34f, 0.77f, 8.52f, 18.89f, 26.83f, 37.2f)
                curveToRelative(17f, 17f, 46.14f, 37.17f, 88.83f, 37.17f)
                reflectiveCurveToRelative(71.87f, -20.21f, 88.83f, -37.17f)
                curveToRelative(18.31f, -18.31f, 26.49f, -36.43f, 26.83f, -37.2f)
                arcTo(4.08f, 4.08f, 0f, false, false, 243.66f, 126.38f)
                close()
                moveToRelative(-32.7f, 35f)
                curveToRelative(-23.07f, 23f, -51f, 34.62f, -83f, 34.62f)
                reflectiveCurveToRelative(-59.89f, -11.65f, -83f, -34.62f)
                arcTo(135.71f, 135.71f, 0f, false, true, 20.44f, 128f)
                arcTo(135.69f, 135.69f, 0f, false, true, 45f, 94.62f)
                curveTo(68.11f, 71.65f, 96f, 60f, 128f, 60f)
                reflectiveCurveToRelative(59.89f, 11.65f, 83f, 34.62f)
                arcTo(135.79f, 135.79f, 0f, false, true, 235.56f, 128f)
                arcTo(135.71f, 135.71f, 0f, false, true, 211f, 161.38f)
                close()
                moveTo(128f, 84f)
                arcToRelative(44f, 44f, 0f, true, false, 44f, 44f)
                arcTo(44.05f, 44.05f, 0f, false, false, 128f, 84f)
                close()
                moveToRelative(0f, 80f)
                arcToRelative(36f, 36f, 0f, true, true, 36f, -36f)
                arcTo(36f, 36f, 0f, false, true, 128f, 164f)
                close()
            }
        }.build()
        return _Eye!!
    }

@Suppress("ObjectPropertyName")
private var _Eye: ImageVector? = null
