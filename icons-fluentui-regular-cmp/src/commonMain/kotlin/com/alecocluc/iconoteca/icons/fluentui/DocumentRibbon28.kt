package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentRibbon28: ImageVector
    get() {
        if (_DocumentRibbon28 != null) {
            return _DocumentRibbon28!!
        }
        _DocumentRibbon28 = ImageVector.Builder(
            name = "DocumentRibbon28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.4f, 2f)
                arcTo(2.4f, 2.4f, 0f, false, false, 4f, 4.4f)
                verticalLineToRelative(9.2f)
                curveToRelative(0.47f, -0.24f, 0.97f, -0.41f, 1.5f, -0.51f)
                verticalLineTo(4.4f)
                curveToRelative(0f, -0.5f, 0.4f, -0.9f, 0.9f, -0.9f)
                horizontalLineTo(14f)
                verticalLineTo(10f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(6.5f)
                verticalLineToRelative(11.6f)
                curveToRelative(0f, 0.5f, -0.4f, 0.9f, -0.9f, 0.9f)
                horizontalLineTo(11f)
                verticalLineTo(26f)
                horizontalLineToRelative(10.6f)
                arcToRelative(2.4f, 2.4f, 0f, false, false, 2.4f, -2.4f)
                verticalLineTo(11.58f)
                curveToRelative(0f, -0.73f, -0.29f, -1.43f, -0.8f, -1.95f)
                lineTo(16.25f, 2.7f)
                arcToRelative(2.4f, 2.4f, 0f, false, false, -1.7f, -0.7f)
                horizontalLineTo(6.4f)
                close()
                moveToRelative(15.54f, 8.5f)
                horizontalLineTo(16f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(4.06f)
                lineToRelative(6.44f, 6.44f)
                close()
                moveTo(5.5f, 14.1f)
                arcTo(4.48f, 4.48f, 0f, false, false, 2f, 18.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 3.5f, -4.39f)
                close()
                moveToRelative(-0.04f, 11.7f)
                lineTo(6.5f, 25f)
                lineToRelative(2.37f, 1.85f)
                arcTo(0.7f, 0.7f, 0f, false, false, 10f, 26.3f)
                verticalLineToRelative(-3.56f)
                arcToRelative(5.48f, 5.48f, 0f, false, true, -7f, 0f)
                verticalLineToRelative(3.56f)
                arcToRelative(0.7f, 0.7f, 0f, false, false, 1.13f, 0.55f)
                lineToRelative(1.33f, -1.04f)
                close()
            }
        }.build()
        return _DocumentRibbon28!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentRibbon28: ImageVector? = null
