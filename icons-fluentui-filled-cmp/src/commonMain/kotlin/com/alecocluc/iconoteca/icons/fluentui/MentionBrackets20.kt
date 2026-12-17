package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MentionBrackets20: ImageVector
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
                moveTo(4.75f, 2f)
                arcTo(2.75f, 2.75f, 0f, false, false, 2f, 4.75f)
                verticalLineToRelative(10.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 4.75f, 18f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-1.5f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineTo(4.75f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-1.5f)
                close()
                moveToRelative(7f, 5.25f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(10f)
                arcToRelative(4f, 4f, 0f, true, false, -4.24f, 4f)
                arcToRelative(4.1f, 4.1f, 0f, false, false, 1.29f, -0.13f)
                curveToRelative(0.35f, -0.1f, 0.75f, 0.05f, 0.89f, 0.39f)
                curveToRelative(0.17f, 0.43f, -0.03f, 0.93f, -0.47f, 1.05f)
                arcTo(5.5f, 5.5f, 0f, true, true, 15.5f, 10f)
                verticalLineToRelative(0.74f)
                curveToRelative(0f, 0.46f, -0.14f, 0.88f, -0.37f, 1.24f)
                lineToRelative(-0.13f, 0.3f)
                verticalLineToRelative(-0.13f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -3.58f, -0.1f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -0.37f, -4.33f)
                curveToRelative(0.1f, -0.28f, 0.38f, -0.48f, 0.7f, -0.48f)
                close()
                moveTo(10f, 9f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
                moveToRelative(8f, -4.25f)
                arcTo(2.75f, 2.75f, 0f, false, false, 15.25f, 2f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(10.5f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(1.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 18f, 15.25f)
                verticalLineTo(4.75f)
                close()
            }
        }.build()
        return _MentionBrackets20!!
    }

@Suppress("ObjectPropertyName")
private var _MentionBrackets20: ImageVector? = null
