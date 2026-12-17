package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CloudBeaker20: ImageVector
    get() {
        if (_CloudBeaker20 != null) {
            return _CloudBeaker20!!
        }
        _CloudBeaker20 = ImageVector.Builder(
            name = "CloudBeaker20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.62f, 8f)
                curveToRelative(-0.32f, -2.21f, -1.9f, -4f, -4.62f, -4f)
                curveToRelative(-2.82f, 0f, -4.41f, 1.9f, -4.65f, 4.25f)
                horizontalLineTo(5.1f)
                arcTo(3.34f, 3.34f, 0f, false, false, 2f, 11.62f)
                arcTo(3.33f, 3.33f, 0f, false, false, 5.28f, 15f)
                horizontalLineToRelative(6.5f)
                lineToRelative(0.52f, -1f)
                horizontalLineTo(5.28f)
                arcTo(2.33f, 2.33f, 0f, false, true, 3f, 11.62f)
                arcToRelative(2.33f, 2.33f, 0f, false, true, 2.28f, -2.37f)
                horizontalLineToRelative(0.07f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -0.9f)
                curveTo(6.55f, 6.32f, 7.89f, 5f, 10f, 5f)
                curveToRelative(1.99f, 0f, 3.3f, 1.18f, 3.6f, 3f)
                horizontalLineToRelative(1.02f)
                close()
                moveTo(17f, 12.4f)
                arcToRelative(2f, 2f, 0f, false, false, 0.22f, 0.92f)
                lineToRelative(0.35f, 0.68f)
                horizontalLineToRelative(-4.14f)
                lineToRelative(0.34f, -0.67f)
                arcToRelative(2f, 2f, 0f, false, false, 0.23f, -0.92f)
                verticalLineTo(10f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(17f)
                verticalLineToRelative(2.4f)
                close()
                moveTo(12.9f, 15f)
                lineToRelative(-0.79f, 1.54f)
                arcTo(1f, 1f, 0f, false, false, 13f, 18f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, false, false, 0.88f, -1.46f)
                lineToRelative(-0.8f, -1.54f)
                horizontalLineToRelative(-5.17f)
                close()
            }
        }.build()
        return _CloudBeaker20!!
    }

@Suppress("ObjectPropertyName")
private var _CloudBeaker20: ImageVector? = null
