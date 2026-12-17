package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Liquor: ImageVector
    get() {
        if (_Liquor != null) {
            return _Liquor!!
        }
        _Liquor = ImageVector.Builder(
            name = "Liquor",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(16f, 4f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-1f)
                close()
                moveTo(6f, 15f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-1f)
                horizontalLineTo(5f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                close()
                moveToRelative(7f, -1f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-7f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 14f)
                curveToRelative(0f, 1.3f, 0.84f, 2.4f, 2f, 2.82f)
                verticalLineTo(20f)
                horizontalLineTo(3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-2f)
                horizontalLineTo(7f)
                verticalLineToRelative(-3.18f)
                curveTo(8.16f, 16.4f, 9f, 15.3f, 9f, 14f)
                verticalLineTo(6f)
                horizontalLineTo(3f)
                verticalLineToRelative(8f)
                close()
                moveToRelative(2f, -6f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(3f)
                horizontalLineTo(5f)
                verticalLineTo(8f)
                close()
                moveToRelative(0f, 5f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(15.64f, -4.46f)
                lineToRelative(-0.96f, -0.32f)
                arcToRelative(1f, 1f, 0f, false, true, -0.68f, -0.95f)
                verticalLineTo(3f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                horizontalLineToRelative(-3f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                verticalLineToRelative(4.28f)
                arcToRelative(1f, 1f, 0f, false, true, -0.68f, 0.95f)
                lineToRelative(-0.96f, 0.32f)
                curveToRelative(-0.81f, 0.28f, -1.36f, 1.04f, -1.36f, 1.9f)
                verticalLineTo(20f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(7f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineToRelative(-9.56f)
                curveToRelative(0f, -0.86f, -0.55f, -1.62f, -1.36f, -1.9f)
                close()
                moveTo(16f, 4f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-1f)
                verticalLineTo(4f)
                close()
                moveToRelative(4f, 16f)
                horizontalLineToRelative(-7f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(0f, -4f)
                horizontalLineToRelative(-7f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(0f, -4f)
                horizontalLineToRelative(-7f)
                verticalLineToRelative(-1.56f)
                lineToRelative(0.95f, -0.32f)
                curveTo(15.18f, 9.72f, 16f, 8.57f, 16f, 7.28f)
                verticalLineTo(7f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(0.28f)
                arcToRelative(3f, 3f, 0f, false, false, 2.05f, 2.85f)
                lineToRelative(0.95f, 0.31f)
                verticalLineTo(12f)
                close()
            }
        }.build()
        return _Liquor!!
    }

@Suppress("ObjectPropertyName")
private var _Liquor: ImageVector? = null
