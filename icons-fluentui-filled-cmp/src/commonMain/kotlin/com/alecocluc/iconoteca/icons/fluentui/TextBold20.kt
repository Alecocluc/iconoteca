package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextBold20: ImageVector
    get() {
        if (_TextBold20 != null) {
            return _TextBold20!!
        }
        _TextBold20 = ImageVector.Builder(
            name = "TextBold20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 4.5f)
                curveTo(5f, 3.67f, 5.67f, 3f, 6.5f, 3f)
                horizontalLineToRelative(3.88f)
                arcToRelative(4.12f, 4.12f, 0f, false, true, 3.44f, 6.39f)
                arcToRelative(4.24f, 4.24f, 0f, false, true, 1.43f, 3.24f)
                arcTo(4.36f, 4.36f, 0f, false, true, 10.88f, 17f)
                horizontalLineTo(6.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5f, 15.5f)
                verticalLineToRelative(-11f)
                close()
                moveTo(8f, 6f)
                verticalLineToRelative(2.25f)
                horizontalLineToRelative(2.38f)
                arcToRelative(1.13f, 1.13f, 0f, false, false, 0f, -2.25f)
                horizontalLineTo(8f)
                close()
                moveToRelative(0f, 5.25f)
                verticalLineTo(14f)
                horizontalLineToRelative(2.88f)
                curveToRelative(0.7f, 0f, 1.37f, -0.54f, 1.37f, -1.37f)
                curveToRelative(0f, -0.84f, -0.69f, -1.38f, -1.37f, -1.38f)
                horizontalLineTo(8f)
                close()
            }
        }.build()
        return _TextBold20!!
    }

@Suppress("ObjectPropertyName")
private var _TextBold20: ImageVector? = null
