package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextWholeWord16: ImageVector
    get() {
        if (_TextWholeWord16 != null) {
            return _TextWholeWord16!!
        }
        _TextWholeWord16 = ImageVector.Builder(
            name = "TextWholeWord16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-0.1f)
                curveToRelative(0.42f, 0.38f, 0.94f, 0.6f, 1.5f, 0.6f)
                curveToRelative(1.38f, 0f, 2.5f, -1.34f, 2.5f, -3f)
                reflectiveCurveToRelative(-1.12f, -3f, -2.5f, -3f)
                curveToRelative(-0.56f, 0f, -1.08f, 0.22f, -1.5f, 0.6f)
                verticalLineTo(2f)
                close()
                moveToRelative(3f, 7f)
                curveToRelative(0f, 1.28f, -0.84f, 2f, -1.5f, 2f)
                reflectiveCurveTo(10f, 10.28f, 10f, 9f)
                reflectiveCurveToRelative(0.84f, -2f, 1.5f, -2f)
                reflectiveCurveToRelative(1.5f, 0.72f, 1.5f, 2f)
                close()
                moveTo(7f, 7.83f)
                verticalLineTo(7.7f)
                curveToRelative(-0.06f, -1.21f, -0.83f, -1.97f, -2.14f, -2.03f)
                horizontalLineToRelative(-0.2f)
                arcToRelative(2.97f, 2.97f, 0f, false, false, -1.78f, 0.42f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.57f, 0.82f)
                curveToRelative(0.27f, -0.19f, 0.72f, -0.28f, 1.36f, -0.24f)
                curveToRelative(0.82f, 0.04f, 1.18f, 0.4f, 1.19f, 1.14f)
                arcToRelative(5.03f, 5.03f, 0f, false, false, -1.9f, -0.14f)
                curveTo(2.8f, 7.83f, 2f, 8.68f, 2f, 9.83f)
                curveToRelative(0f, 1.3f, 0.94f, 2.17f, 2.17f, 2.17f)
                curveToRelative(0.56f, 0f, 1.17f, -0.2f, 1.83f, -0.57f)
                verticalLineToRelative(0.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, 0.43f)
                horizontalLineToRelative(0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.43f, -0.5f)
                verticalLineTo(7.84f)
                close()
                moveToRelative(-2.77f, 0.86f)
                arcToRelative(4.04f, 4.04f, 0f, false, true, 1.57f, 0.13f)
                lineToRelative(0.2f, 0.06f)
                verticalLineToRelative(1.39f)
                lineToRelative(-0.17f, 0.11f)
                curveToRelative(-0.65f, 0.43f, -1.21f, 0.64f, -1.66f, 0.64f)
                curveToRelative(-0.7f, 0f, -1.17f, -0.43f, -1.17f, -1.16f)
                curveToRelative(0f, -0.63f, 0.4f, -1.07f, 1.23f, -1.17f)
                close()
                moveTo(16f, 13.5f)
                verticalLineTo(13f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, 0f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(13f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, 0f)
                verticalLineToRelative(0.5f)
                arcTo(1.5f, 1.5f, 0f, false, false, 1.5f, 15f)
                horizontalLineToRelative(13f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.5f, -1.5f)
                close()
            }
        }.build()
        return _TextWholeWord16!!
    }

@Suppress("ObjectPropertyName")
private var _TextWholeWord16: ImageVector? = null
