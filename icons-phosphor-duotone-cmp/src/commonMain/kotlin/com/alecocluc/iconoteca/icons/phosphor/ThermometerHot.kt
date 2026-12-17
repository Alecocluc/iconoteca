package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ThermometerHot: ImageVector
    get() {
        if (_ThermometerHot != null) {
            return _ThermometerHot!!
        }
        _ThermometerHot = ImageVector.Builder(
            name = "ThermometerHot",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(152f, 138f)
                verticalLineTo(48f)
                arcToRelative(32f, 32f, 0f, false, false, -64f, 0f)
                verticalLineToRelative(90f)
                arcToRelative(56f, 56f, 0f, true, false, 64f, 0f)
                close()
                moveToRelative(-32f, 70f)
                arcToRelative(24f, 24f, 0f, true, true, 24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 120f, 208f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(177.41f, 80.54f)
                arcToRelative(8f, 8f, 0f, false, true, 2.05f, -11.12f)
                curveToRelative(10.4f, -7.18f, 26.68f, -7.18f, 37.08f, 0f)
                curveToRelative(5f, 3.47f, 13.88f, 3.47f, 18.92f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, 9.08f, 13.16f)
                arcToRelative(34.64f, 34.64f, 0f, false, true, -37.08f, 0f)
                curveToRelative(-5f, -3.47f, -13.88f, -3.47f, -18.92f, 0f)
                arcTo(8f, 8f, 0f, false, true, 177.41f, 80.54f)
                close()
                moveToRelative(58.05f, 20.88f)
                curveToRelative(-5f, 3.47f, -13.88f, 3.47f, -18.92f, 0f)
                curveToRelative(-10.4f, -7.18f, -26.68f, -7.18f, -37.08f, 0f)
                arcToRelative(8f, 8f, 0f, true, false, 9.08f, 13.16f)
                curveToRelative(5f, -3.47f, 13.88f, -3.47f, 18.92f, 0f)
                arcToRelative(34.64f, 34.64f, 0f, false, false, 37.08f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, -9.08f, -13.16f)
                close()
                moveTo(152f, 184f)
                arcToRelative(32f, 32f, 0f, true, true, -40f, -31f)
                verticalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineTo(153f)
                arcTo(32.06f, 32.06f, 0f, false, true, 152f, 184f)
                close()
                moveToRelative(-16f, 0f)
                arcToRelative(16f, 16f, 0f, true, false, -16f, 16f)
                arcTo(16f, 16f, 0f, false, false, 136f, 184f)
                close()
                moveToRelative(48f, 0f)
                arcTo(64f, 64f, 0f, true, true, 80f, 134f)
                verticalLineTo(48f)
                arcToRelative(40f, 40f, 0f, false, true, 80f, 0f)
                verticalLineToRelative(86f)
                arcTo(64.08f, 64.08f, 0f, false, true, 184f, 184f)
                close()
                moveToRelative(-16f, 0f)
                arcToRelative(48.08f, 48.08f, 0f, false, false, -20.58f, -39.4f)
                arcTo(8f, 8f, 0f, false, true, 144f, 138f)
                verticalLineTo(48f)
                arcToRelative(24f, 24f, 0f, false, false, -48f, 0f)
                verticalLineToRelative(90f)
                arcToRelative(8f, 8f, 0f, false, true, -3.42f, 6.56f)
                arcTo(48f, 48f, 0f, true, false, 168f, 184f)
                close()
            }
        }.build()
        return _ThermometerHot!!
    }

@Suppress("ObjectPropertyName")
private var _ThermometerHot: ImageVector? = null
