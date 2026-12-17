package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.Dry: ImageVector
    get() {
        if (_Dry != null) {
            return _Dry!!
        }
        _Dry = ImageVector.Builder(
            name = "Dry",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(15.65f, 4.86f)
                lineToRelative(-0.07f, -0.07f)
                curveToRelative(-0.57f, -0.62f, -0.82f, -1.41f, -0.67f, -2.2f)
                lineTo(15f, 2f)
                horizontalLineToRelative(-1.89f)
                lineToRelative(-0.06f, 0.43f)
                curveToRelative(-0.2f, 1.36f, 0.27f, 2.71f, 1.3f, 3.72f)
                lineToRelative(0.07f, 0.06f)
                curveToRelative(0.57f, 0.62f, 0.82f, 1.41f, 0.67f, 2.2f)
                lineToRelative(-0.11f, 0.59f)
                horizontalLineToRelative(1.91f)
                lineToRelative(0.06f, -0.43f)
                curveToRelative(0.21f, -1.36f, -0.27f, -2.71f, -1.3f, -3.71f)
                close()
                moveToRelative(4f, 0f)
                lineToRelative(-0.07f, -0.07f)
                curveToRelative(-0.57f, -0.62f, -0.82f, -1.41f, -0.67f, -2.2f)
                lineTo(19f, 2f)
                horizontalLineToRelative(-1.89f)
                lineToRelative(-0.06f, 0.43f)
                curveToRelative(-0.2f, 1.36f, 0.27f, 2.71f, 1.3f, 3.72f)
                lineToRelative(0.07f, 0.06f)
                curveToRelative(0.57f, 0.62f, 0.82f, 1.41f, 0.67f, 2.2f)
                lineToRelative(-0.11f, 0.59f)
                horizontalLineToRelative(1.91f)
                lineToRelative(0.06f, -0.43f)
                curveToRelative(0.21f, -1.36f, -0.27f, -2.71f, -1.3f, -3.71f)
                close()
                moveTo(9.12f, 5f)
                lineToRelative(-7.18f, 6.79f)
                curveToRelative(-0.6f, 0.56f, -0.94f, 1.35f, -0.94f, 2.18f)
                verticalLineTo(20f)
                curveToRelative(0f, 1.66f, 1.34f, 3f, 3f, 3f)
                horizontalLineToRelative(13.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, -2.5f)
                horizontalLineTo(12f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(7.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, -2.5f)
                horizontalLineTo(12f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(8.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, -2.5f)
                horizontalLineTo(12f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(6.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, -2.5f)
                horizontalLineTo(8.86f)
                curveToRelative(0.64f, -1.11f, 1.48f, -2.58f, 1.49f, -2.61f)
                arcToRelative(1.065f, 1.065f, 0f, false, false, -0.12f, -1.23f)
                curveTo(10.22f, 6.12f, 9.12f, 5f, 9.12f, 5f)
                close()
            }
        }.build()
        return _Dry!!
    }

@Suppress("ObjectPropertyName")
private var _Dry: ImageVector? = null
