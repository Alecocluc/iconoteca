package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextHeader4LinesCaret20: ImageVector
    get() {
        if (_TextHeader4LinesCaret20 != null) {
            return _TextHeader4LinesCaret20!!
        }
        _TextHeader4LinesCaret20 = ImageVector.Builder(
            name = "TextHeader4LinesCaret20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.25f, 15.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(14.5f)
                close()
                moveToRelative(0f, -4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(14.5f)
                close()
                moveToRelative(-6.08f, -9.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.33f, 0.47f)
                verticalLineTo(6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                verticalLineToRelative(0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(7.5f)
                horizontalLineTo(8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.58f, -1.22f)
                lineToRelative(3.25f, -4f)
                close()
                moveTo(2.75f, 2f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-2f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.5f, 0f)
                verticalLineToRelative(5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                verticalLineToRelative(-5.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(14.58f, 2f)
                curveToRelative(0.27f, 0f, 0.52f, 0.18f, 0.62f, 0.46f)
                curveToRelative(0.1f, 0.28f, 0.05f, 0.6f, -0.15f, 0.82f)
                lineToRelative(-1.33f, 1.5f)
                curveToRelative(-0.26f, 0.3f, -0.68f, 0.3f, -0.94f, 0f)
                lineToRelative(-1.33f, -1.5f)
                arcToRelative(0.82f, 0.82f, 0f, false, true, -0.15f, -0.82f)
                curveToRelative(0.1f, -0.28f, 0.35f, -0.46f, 0.62f, -0.46f)
                horizontalLineToRelative(2.66f)
                close()
                moveToRelative(-7.25f, 2f)
                horizontalLineTo(11f)
                verticalLineTo(4.86f)
                lineTo(10.08f, 6f)
                close()
            }
        }.build()
        return _TextHeader4LinesCaret20!!
    }

@Suppress("ObjectPropertyName")
private var _TextHeader4LinesCaret20: ImageVector? = null
