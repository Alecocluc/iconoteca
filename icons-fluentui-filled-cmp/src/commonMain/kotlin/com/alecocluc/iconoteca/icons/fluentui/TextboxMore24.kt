package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextboxMore24: ImageVector
    get() {
        if (_TextboxMore24 != null) {
            return _TextboxMore24!!
        }
        _TextboxMore24 = ImageVector.Builder(
            name = "TextboxMore24",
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
                verticalLineToRelative(12.3f)
                arcToRelative(2.51f, 2.51f, 0f, false, false, -2.94f, 1.9f)
                curveToRelative(0f, 0.03f, -0.03f, 0.05f, -0.06f, 0.05f)
                arcToRelative(0.06f, 0.06f, 0f, false, true, -0.06f, -0.05f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -4.88f, 0f)
                curveToRelative(0f, 0.03f, -0.03f, 0.05f, -0.06f, 0.05f)
                arcToRelative(0.06f, 0.06f, 0f, false, true, -0.06f, -0.05f)
                arcTo(2.5f, 2.5f, 0f, false, false, 8.05f, 21f)
                horizontalLineToRelative(-2.3f)
                arcTo(2.75f, 2.75f, 0f, false, true, 3f, 18.25f)
                verticalLineTo(5.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 5.75f, 3f)
                horizontalLineToRelative(12.5f)
                close()
                moveTo(15f, 12.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-7.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.1f, 1.5f)
                horizontalLineToRelative(7.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.65f, -0.75f)
                close()
                moveToRelative(2.25f, 3.25f)
                horizontalLineTo(6.65f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.1f, 1.5f)
                horizontalLineToRelative(10.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.1f, -1.5f)
                close()
                moveTo(18f, 8.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(6.65f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.1f, 1.5f)
                horizontalLineToRelative(10.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.65f, -0.75f)
                close()
                moveTo(12f, 20.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
                moveToRelative(3.5f, 1.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
                moveToRelative(5f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
            }
        }.build()
        return _TextboxMore24!!
    }

@Suppress("ObjectPropertyName")
private var _TextboxMore24: ImageVector? = null
