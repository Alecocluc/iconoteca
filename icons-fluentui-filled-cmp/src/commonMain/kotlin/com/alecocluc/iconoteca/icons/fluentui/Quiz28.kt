package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Quiz28: ImageVector
    get() {
        if (_Quiz28 != null) {
            return _Quiz28!!
        }
        _Quiz28 = ImageVector.Builder(
            name = "Quiz28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.25f, 3f)
                arcTo(3.75f, 3.75f, 0f, false, true, 25f, 6.75f)
                verticalLineToRelative(14.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 21.25f, 25f)
                horizontalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 3f, 21.25f)
                verticalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 6.75f, 3f)
                horizontalLineToRelative(14.5f)
                close()
                moveTo(6.75f, 20f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(14.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(6.75f)
                close()
                moveToRelative(0f, -4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(14.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                horizontalLineTo(6.75f)
                close()
                moveTo(11.5f, 6f)
                curveToRelative(-0.3f, 0f, -0.57f, 0.18f, -0.69f, 0.46f)
                lineToRelative(-2.75f, 6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.38f, 0.58f)
                lineToRelative(0.44f, -1.04f)
                horizontalLineToRelative(3.24f)
                lineToRelative(0.44f, 1.04f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.38f, -0.58f)
                lineToRelative(-2.75f, -6.5f)
                arcTo(0.75f, 0.75f, 0f, false, false, 11.5f, 6f)
                close()
                moveToRelative(6.25f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineTo(8f)
                horizontalLineToRelative(-1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineTo(17f)
                verticalLineToRelative(1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(18.5f)
                verticalLineTo(6.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                close()
                moveToRelative(-5.27f, 5f)
                horizontalLineToRelative(-1.96f)
                lineToRelative(0.98f, -2.33f)
                lineToRelative(0.98f, 2.33f)
                close()
            }
        }.build()
        return _Quiz28!!
    }

@Suppress("ObjectPropertyName")
private var _Quiz28: ImageVector? = null
