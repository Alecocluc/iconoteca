package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextPositionThrough24: ImageVector
    get() {
        if (_TextPositionThrough24 != null) {
            return _TextPositionThrough24!!
        }
        _TextPositionThrough24 = ImageVector.Builder(
            name = "TextPositionThrough24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.75f, 4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(16.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(3.75f)
                close()
                moveTo(3f, 8.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(4.68f)
                arcTo(5f, 5f, 0f, false, false, 7.42f, 9f)
                horizontalLineTo(3.75f)
                arcTo(0.75f, 0.75f, 0f, false, true, 3f, 8.25f)
                close()
                moveTo(15.46f, 9f)
                arcToRelative(4.02f, 4.02f, 0f, false, false, -5.4f, -1.5f)
                arcTo(4.02f, 4.02f, 0f, false, false, 8f, 11f)
                verticalLineToRelative(4.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.5f, 0f)
                verticalLineTo(11f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 5f, 0f)
                verticalLineToRelative(4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.75f, 0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.75f, -0.75f)
                verticalLineTo(11f)
                curveToRelative(0f, -0.73f, -0.2f, -1.41f, -0.54f, -2f)
                close()
                moveTo(3.75f, 11f)
                horizontalLineTo(7f)
                verticalLineToRelative(1.5f)
                horizontalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveToRelative(0f, 3.5f)
                horizontalLineTo(7f)
                verticalLineToRelative(1.25f)
                curveToRelative(0f, 0.08f, 0f, 0.17f, 0.02f, 0.25f)
                horizontalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveToRelative(9.75f, 1.25f)
                curveToRelative(0f, 0.08f, 0f, 0.17f, 0.02f, 0.25f)
                horizontalLineToRelative(-3.04f)
                lineToRelative(0.02f, -0.25f)
                verticalLineTo(14.5f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(1.25f)
                close()
                moveToRelative(6.75f, -3.25f)
                horizontalLineTo(17f)
                verticalLineTo(11f)
                horizontalLineToRelative(3.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                close()
                moveTo(17f, 15.75f)
                curveToRelative(0f, 0.08f, 0f, 0.17f, -0.02f, 0.25f)
                horizontalLineToRelative(3.27f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(17f)
                verticalLineToRelative(1.25f)
                close()
                moveToRelative(-3.5f, -3.25f)
                horizontalLineToRelative(-3f)
                verticalLineTo(11f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(1.5f)
                close()
                moveToRelative(2.07f, -5f)
                arcTo(5f, 5f, 0f, false, true, 16.58f, 9f)
                horizontalLineToRelative(3.67f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-4.68f)
                close()
                moveTo(3.75f, 18f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(16.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(3.75f)
                close()
            }
        }.build()
        return _TextPositionThrough24!!
    }

@Suppress("ObjectPropertyName")
private var _TextPositionThrough24: ImageVector? = null
