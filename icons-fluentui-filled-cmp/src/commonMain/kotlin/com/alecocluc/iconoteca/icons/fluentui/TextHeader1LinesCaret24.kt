package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextHeader1LinesCaret24: ImageVector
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
                moveTo(3f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(2.5f)
                horizontalLineToRelative(3f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(7.5f)
                horizontalLineTo(4f)
                verticalLineTo(10f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(14.56f, 3.46f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.69f, -0.46f)
                horizontalLineToRelative(3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.53f, 1.28f)
                lineToRelative(-1.5f, 1.5f)
                curveToRelative(-0.3f, 0.3f, -0.77f, 0.3f, -1.06f, 0f)
                lineToRelative(-1.5f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.16f, -0.82f)
                close()
                moveTo(3f, 19f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(18f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(3f)
                close()
                moveToRelative(-1f, -4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(18f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(11f, -5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.89f, -0.46f)
                curveToRelative(-0.5f, 1f, -1.53f, 1.55f, -1.56f, 1.56f)
                arcToRelative(1f, 1f, 0f, false, false, -0.44f, 1.34f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 0.42f)
                curveToRelative(0.09f, -0.05f, 0.27f, -0.15f, 0.49f, -0.3f)
                verticalLineTo(10f)
                close()
            }
        }.build()
        return _TextHeader1LinesCaret24!!
    }

@Suppress("ObjectPropertyName")
private var _TextHeader1LinesCaret24: ImageVector? = null
