package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MentionBrackets20: ImageVector
    get() {
        if (_MentionBrackets20 != null) {
            return _MentionBrackets20!!
        }
        _MentionBrackets20 = ImageVector.Builder(
            name = "MentionBrackets20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 3f)
                curveTo(3.67f, 3f, 3f, 3.67f, 3f, 4.5f)
                verticalLineToRelative(11f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-2f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 15.5f)
                verticalLineToRelative(-11f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(11f, 14f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-11f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(2f)
                arcTo(2.5f, 2.5f, 0f, false, true, 18f, 4.5f)
                verticalLineToRelative(11f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(2f)
                close()
                moveToRelative(-4f, -7f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0f)
                close()
                moveTo(10f, 7.5f)
                curveToRelative(0.56f, 0f, 1.08f, 0.19f, 1.5f, 0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(10f)
                arcToRelative(4f, 4f, 0f, true, false, -4.24f, 4f)
                horizontalLineToRelative(0.02f)
                arcToRelative(3.99f, 3.99f, 0f, false, false, 1.58f, -0.23f)
                curveToRelative(0.3f, -0.1f, 0.64f, 0.11f, 0.64f, 0.43f)
                curveToRelative(0f, 0.23f, -0.14f, 0.45f, -0.36f, 0.53f)
                arcTo(5f, 5f, 0f, true, true, 15f, 10f)
                verticalLineToRelative(0.75f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -3.2f, 0.98f)
                arcTo(2.5f, 2.5f, 0f, false, true, 7.5f, 10f)
                arcTo(2.5f, 2.5f, 0f, false, true, 10f, 7.5f)
                close()
            }
        }.build()
        return _MentionBrackets20!!
    }

@Suppress("ObjectPropertyName")
private var _MentionBrackets20: ImageVector? = null
