package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Bathtub: ImageVector
    get() {
        if (_Bathtub != null) {
            return _Bathtub!!
        }
        _Bathtub = ImageVector.Builder(
            name = "Bathtub",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(4f, 15f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(4f)
                horizontalLineTo(4f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 7f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 13f)
                verticalLineTo(4.83f)
                curveTo(20f, 3.27f, 18.73f, 2f, 17.17f, 2f)
                curveToRelative(-0.75f, 0f, -1.47f, 0.3f, -2f, 0.83f)
                lineToRelative(-1.25f, 1.25f)
                curveToRelative(-0.16f, -0.05f, -0.33f, -0.08f, -0.51f, -0.08f)
                curveToRelative(-0.4f, 0f, -0.77f, 0.12f, -1.08f, 0.32f)
                lineToRelative(2.76f, 2.76f)
                curveToRelative(0.2f, -0.31f, 0.32f, -0.68f, 0.32f, -1.08f)
                curveToRelative(0f, -0.18f, -0.03f, -0.34f, -0.07f, -0.51f)
                lineToRelative(1.25f, -1.25f)
                arcToRelative(0.828f, 0.828f, 0f, false, true, 1.41f, 0.59f)
                verticalLineTo(13f)
                horizontalLineToRelative(-6.85f)
                curveToRelative(-0.3f, -0.21f, -0.57f, -0.45f, -0.82f, -0.72f)
                lineToRelative(-1.4f, -1.55f)
                curveToRelative(-0.19f, -0.21f, -0.43f, -0.38f, -0.69f, -0.5f)
                arcTo(2.251f, 2.251f, 0f, false, false, 5f, 12.25f)
                verticalLineTo(13f)
                horizontalLineTo(2f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(14f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(0f, 6f)
                horizontalLineTo(4f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(4f)
                close()
            }
        }.build()
        return _Bathtub!!
    }

@Suppress("ObjectPropertyName")
private var _Bathtub: ImageVector? = null
