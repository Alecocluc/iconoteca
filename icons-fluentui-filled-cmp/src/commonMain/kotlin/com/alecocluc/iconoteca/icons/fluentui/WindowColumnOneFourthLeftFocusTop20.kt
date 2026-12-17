package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WindowColumnOneFourthLeftFocusTop20: ImageVector
    get() {
        if (_WindowColumnOneFourthLeftFocusTop20 != null) {
            return _WindowColumnOneFourthLeftFocusTop20!!
        }
        _WindowColumnOneFourthLeftFocusTop20 = ImageVector.Builder(
            name = "WindowColumnOneFourthLeftFocusTop20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 3f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3f, 5.5f)
                verticalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.5f, 17f)
                horizontalLineToRelative(9f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 14.5f, 3f)
                horizontalLineToRelative(-9f)
                close()
                moveTo(4f, 14.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(9f)
                horizontalLineToRelative(-0.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 4f, 14.5f)
                close()
                moveTo(7f, 16f)
                verticalLineTo(7f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(7f)
                close()
            }
        }.build()
        return _WindowColumnOneFourthLeftFocusTop20!!
    }

@Suppress("ObjectPropertyName")
private var _WindowColumnOneFourthLeftFocusTop20: ImageVector? = null
