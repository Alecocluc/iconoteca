package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextIndentIncreaseLtrRotate27024: ImageVector
    get() {
        if (_TextIndentIncreaseLtrRotate27024 != null) {
            return _TextIndentIncreaseLtrRotate27024!!
        }
        _TextIndentIncreaseLtrRotate27024 = ImageVector.Builder(
            name = "TextIndentIncreaseLtrRotate27024",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 6.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(9f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-9f)
                close()
                moveTo(9.22f, 21.28f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.07f, -0.98f)
                lineToRelative(0.07f, -0.08f)
                lineToRelative(2f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.98f, -0.07f)
                lineToRelative(0.08f, 0.07f)
                lineToRelative(2f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.98f, 1.13f)
                lineToRelative(-0.08f, -0.07f)
                lineToRelative(-1.47f, -1.47f)
                lineToRelative(-1.47f, 1.47f)
                curveToRelative(-0.3f, 0.3f, -0.77f, 0.3f, -1.06f, 0f)
                close()
                moveTo(11f, 3.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(12f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-12f)
                close()
                moveToRelative(-5f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(9f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-9f)
                close()
            }
        }.build()
        return _TextIndentIncreaseLtrRotate27024!!
    }

@Suppress("ObjectPropertyName")
private var _TextIndentIncreaseLtrRotate27024: ImageVector? = null
