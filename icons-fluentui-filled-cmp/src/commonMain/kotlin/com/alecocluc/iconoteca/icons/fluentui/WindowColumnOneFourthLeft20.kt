package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WindowColumnOneFourthLeft20: ImageVector
    get() {
        if (_WindowColumnOneFourthLeft20 != null) {
            return _WindowColumnOneFourthLeft20!!
        }
        _WindowColumnOneFourthLeft20 = ImageVector.Builder(
            name = "WindowColumnOneFourthLeft20",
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
                verticalLineTo(6f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(-0.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 14.5f, 3f)
                horizontalLineToRelative(-9f)
                close()
                moveTo(17f, 7f)
                horizontalLineTo(7f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(7.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(7f)
                close()
                moveTo(6f, 17f)
                verticalLineTo(7f)
                horizontalLineTo(3f)
                verticalLineToRelative(7.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.5f, 17f)
                horizontalLineTo(6f)
                close()
            }
        }.build()
        return _WindowColumnOneFourthLeft20!!
    }

@Suppress("ObjectPropertyName")
private var _WindowColumnOneFourthLeft20: ImageVector? = null
