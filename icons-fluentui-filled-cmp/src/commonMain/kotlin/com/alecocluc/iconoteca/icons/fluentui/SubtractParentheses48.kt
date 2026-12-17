package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SubtractParentheses48: ImageVector
    get() {
        if (_SubtractParentheses48 != null) {
            return _SubtractParentheses48!!
        }
        _SubtractParentheses48 = ImageVector.Builder(
            name = "SubtractParentheses48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.43f, 10.68f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -1.86f, -2.35f)
                arcTo(19.97f, 19.97f, 0f, false, false, 4f, 24f)
                curveToRelative(0f, 6.35f, 2.96f, 12f, 7.57f, 15.67f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 1.86f, -2.35f)
                arcTo(16.97f, 16.97f, 0f, false, true, 7f, 24f)
                curveToRelative(0f, -5.4f, 2.51f, -10.2f, 6.43f, -13.32f)
                close()
                moveToRelative(23f, -2.35f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.86f, 2.35f)
                arcTo(16.97f, 16.97f, 0f, false, true, 41f, 24f)
                curveToRelative(0f, 5.4f, -2.51f, 10.2f, -6.43f, 13.32f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 1.86f, 2.35f)
                arcTo(19.97f, 19.97f, 0f, false, false, 44f, 24f)
                curveToRelative(0f, -6.35f, -2.96f, -12f, -7.57f, -15.67f)
                close()
                moveTo(15.5f, 22.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                horizontalLineToRelative(17f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                horizontalLineToRelative(-17f)
                close()
            }
        }.build()
        return _SubtractParentheses48!!
    }

@Suppress("ObjectPropertyName")
private var _SubtractParentheses48: ImageVector? = null
