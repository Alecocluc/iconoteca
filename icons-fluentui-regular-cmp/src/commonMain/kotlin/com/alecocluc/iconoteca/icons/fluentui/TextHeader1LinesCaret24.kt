package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextHeader1LinesCaret24: ImageVector
    get() {
        if (_TextHeader1LinesCaret24 != null) {
            return _TextHeader1LinesCaret24!!
        }
        _TextHeader1LinesCaret24 = ImageVector.Builder(
            name = "TextHeader1LinesCaret24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.5f, 2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.42f, -0.34f)
                arcTo(3.86f, 3.86f, 0f, false, true, 11.58f, 4f)
                arcToRelative(3.23f, 3.23f, 0f, false, true, -0.16f, 0.09f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.67f, 1.34f)
                lineToRelative(0.02f, -0.01f)
                arcToRelative(2.96f, 2.96f, 0f, false, false, 0.25f, -0.15f)
                curveToRelative(0.16f, -0.1f, 0.37f, -0.24f, 0.6f, -0.42f)
                lineTo(13f, 4.8f)
                verticalLineToRelative(5.44f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-7.5f)
                close()
                moveTo(2.75f, 2f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineTo(5.5f)
                horizontalLineToRelative(4f)
                verticalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(7f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(3.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-7.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(14.8f, 3.46f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.7f, -0.46f)
                horizontalLineToRelative(3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.53f, 1.28f)
                lineToRelative(-1.5f, 1.5f)
                curveToRelative(-0.3f, 0.3f, -0.77f, 0.3f, -1.06f, 0f)
                lineToRelative(-1.5f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.16f, -0.82f)
                close()
                moveTo(2.76f, 19f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(18.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(2.75f)
                close()
                moveTo(2f, 14.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(18.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
            }
        }.build()
        return _TextHeader1LinesCaret24!!
    }

@Suppress("ObjectPropertyName")
private var _TextHeader1LinesCaret24: ImageVector? = null
