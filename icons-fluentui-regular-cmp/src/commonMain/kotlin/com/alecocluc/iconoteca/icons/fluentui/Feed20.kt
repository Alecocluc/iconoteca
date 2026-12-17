package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Feed20: ImageVector
    get() {
        if (_Feed20 != null) {
            return _Feed20!!
        }
        _Feed20 = ImageVector.Builder(
            name = "Feed20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
                moveTo(5f, 10f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-3f)
                arcTo(0.5f, 0.5f, 0f, false, true, 5f, 10f)
                close()
                moveToRelative(0.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                close()
                moveTo(4f, 17f)
                horizontalLineToRelative(8.47f)
                curveToRelative(0.65f, 0.02f, 1.31f, -0.36f, 1.5f, -1.18f)
                lineTo(14.4f, 14f)
                horizontalLineToRelative(2.11f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(7.58f)
                curveToRelative(0f, -0.98f, -0.75f, -1.56f, -1.52f, -1.58f)
                horizontalLineTo(12f)
                verticalLineTo(4.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-7f)
                curveTo(2.67f, 3f, 2f, 3.67f, 2f, 4.5f)
                verticalLineTo(15f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                close()
                moveTo(3f, 4.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(7f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(10.98f)
                curveToRelative(0f, 0.2f, 0.03f, 0.36f, 0.08f, 0.52f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(4.5f)
                close()
                moveTo(16.5f, 13f)
                horizontalLineToRelative(-1.87f)
                lineToRelative(1.28f, -5.54f)
                curveToRelative(0.15f, -0.64f, 1.09f, -0.53f, 1.09f, 0.12f)
                verticalLineToRelative(4.92f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                close()
                moveTo(12f, 7f)
                horizontalLineToRelative(3.01f)
                arcToRelative(1.8f, 1.8f, 0f, false, false, -0.07f, 0.23f)
                lineTo(13f, 15.6f)
                curveToRelative(-0.14f, 0.58f, -1f, 0.48f, -1f, -0.12f)
                verticalLineTo(7f)
                close()
            }
        }.build()
        return _Feed20!!
    }

@Suppress("ObjectPropertyName")
private var _Feed20: ImageVector? = null
