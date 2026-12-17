package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextboxCheckmark24: ImageVector
    get() {
        if (_TextboxCheckmark24 != null) {
            return _TextboxCheckmark24!!
        }
        _TextboxCheckmark24 = ImageVector.Builder(
            name = "TextboxCheckmark24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.5f, 11f)
                curveToRelative(1.29f, 0f, 2.49f, 0.38f, 3.5f, 1.02f)
                verticalLineTo(5.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 18.25f, 3f)
                horizontalLineTo(5.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 3f, 5.75f)
                verticalLineToRelative(12.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 5.75f, 21f)
                horizontalLineToRelative(6.27f)
                arcToRelative(6.47f, 6.47f, 0f, false, true, -0.94f, -4.5f)
                horizontalLineTo(6.65f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, -1.5f)
                horizontalLineToRelative(4.75f)
                arcToRelative(6.52f, 6.52f, 0f, false, true, 1.85f, -2.5f)
                horizontalLineTo(6.65f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, -1.5f)
                horizontalLineToRelative(7.6f)
                curveToRelative(0.29f, 0.05f, 0.52f, 0.25f, 0.61f, 0.51f)
                arcTo(6.48f, 6.48f, 0f, false, true, 17.5f, 11f)
                close()
                moveTo(6.75f, 8.5f)
                horizontalLineToRelative(-0.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, -1.5f)
                horizontalLineToRelative(10.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, 1.5f)
                horizontalLineTo(6.75f)
                close()
                moveToRelative(16.25f, 9f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-2.15f, -2.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-3.65f, 3.64f)
                lineToRelative(-1.65f, -1.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(2f, 2f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(4f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
            }
        }.build()
        return _TextboxCheckmark24!!
    }

@Suppress("ObjectPropertyName")
private var _TextboxCheckmark24: ImageVector? = null
