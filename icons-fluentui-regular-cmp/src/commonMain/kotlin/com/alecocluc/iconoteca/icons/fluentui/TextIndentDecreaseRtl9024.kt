package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextIndentDecreaseRtl9024: ImageVector
    get() {
        if (_TextIndentDecreaseRtl9024 != null) {
            return _TextIndentDecreaseRtl9024!!
        }
        _TextIndentDecreaseRtl9024 = ImageVector.Builder(
            name = "TextIndentDecreaseRtl9024",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.25f, 5.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(9f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-9f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(5f, -3f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(12f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-12f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(5f, 3f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(9f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-9f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(-2.4f, 13.7f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.13f, -0.98f)
                lineToRelative(-1.47f, 1.47f)
                lineToRelative(-1.47f, -1.47f)
                lineToRelative(-0.08f, -0.07f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.98f, 1.13f)
                lineToRelative(2f, 2f)
                lineToRelative(0.08f, 0.07f)
                curveToRelative(0.3f, 0.22f, 0.71f, 0.2f, 0.98f, -0.07f)
                lineToRelative(2f, -2f)
                lineToRelative(0.07f, -0.08f)
                close()
            }
        }.build()
        return _TextIndentDecreaseRtl9024!!
    }

@Suppress("ObjectPropertyName")
private var _TextIndentDecreaseRtl9024: ImageVector? = null
