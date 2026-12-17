package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DataUsage24: ImageVector
    get() {
        if (_DataUsage24 != null) {
            return _DataUsage24!!
        }
        _DataUsage24 = ImageVector.Builder(
            name = "DataUsage24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.25f, 3f)
                arcTo(2.75f, 2.75f, 0f, false, true, 21f, 5.75f)
                verticalLineToRelative(12.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 18.25f, 21f)
                horizontalLineTo(5.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 3f, 18.25f)
                verticalLineTo(5.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 5.75f, 3f)
                horizontalLineToRelative(12.5f)
                close()
                moveToRelative(0f, 1.5f)
                horizontalLineTo(5.75f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(12.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(12.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineTo(5.75f)
                curveToRelative(0f, -0.7f, -0.56f, -1.25f, -1.25f, -1.25f)
                close()
                moveTo(7.75f, 9f)
                curveToRelative(0.38f, 0f, 0.7f, 0.28f, 0.74f, 0.64f)
                lineToRelative(0.01f, 0.1f)
                verticalLineToRelative(6.51f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0.1f)
                verticalLineToRelative(-6.6f)
                curveToRelative(0f, -0.42f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(8.5f, -2f)
                curveToRelative(0.38f, 0f, 0.7f, 0.27f, 0.74f, 0.63f)
                lineToRelative(0.01f, 0.1f)
                verticalLineToRelative(8.54f)
                curveToRelative(0f, 0.4f, -0.34f, 0.73f, -0.75f, 0.73f)
                arcToRelative(0.74f, 0.74f, 0f, false, true, -0.74f, -0.63f)
                lineToRelative(-0.01f, -0.1f)
                verticalLineTo(7.73f)
                curveToRelative(0f, -0.4f, 0.34f, -0.73f, 0.75f, -0.73f)
                close()
                moveToRelative(-4.27f, 5f)
                curveToRelative(0.37f, 0f, 0.67f, 0.26f, 0.73f, 0.62f)
                verticalLineToRelative(0.1f)
                lineToRelative(0.04f, 3.54f)
                curveToRelative(0f, 0.4f, -0.32f, 0.73f, -0.73f, 0.74f)
                arcToRelative(0.73f, 0.73f, 0f, false, true, -0.73f, -0.62f)
                verticalLineToRelative(-0.1f)
                lineToRelative(-0.04f, -3.55f)
                curveToRelative(0f, -0.4f, 0.32f, -0.73f, 0.73f, -0.73f)
                close()
            }
        }.build()
        return _DataUsage24!!
    }

@Suppress("ObjectPropertyName")
private var _DataUsage24: ImageVector? = null
