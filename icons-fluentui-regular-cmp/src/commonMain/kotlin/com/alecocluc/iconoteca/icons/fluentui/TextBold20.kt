package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextBold20: ImageVector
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
                moveTo(5.5f, 4.25f)
                curveTo(5.5f, 3.56f, 6.06f, 3f, 6.75f, 3f)
                horizontalLineToRelative(3.5f)
                arcToRelative(4f, 4f, 0f, false, true, 3.17f, 6.44f)
                curveToRelative(0.9f, 0.7f, 1.58f, 1.8f, 1.58f, 3.31f)
                arcTo(4.23f, 4.23f, 0f, false, true, 10.75f, 17f)
                horizontalLineToRelative(-4f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineTo(4.25f)
                close()
                moveTo(8f, 11f)
                verticalLineToRelative(3.5f)
                horizontalLineToRelative(2.75f)
                curveToRelative(0.81f, 0f, 1.75f, -0.62f, 1.75f, -1.75f)
                reflectiveCurveTo(11.56f, 11f, 10.75f, 11f)
                horizontalLineTo(8f)
                close()
                moveToRelative(0f, -2.5f)
                horizontalLineToRelative(2.25f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                horizontalLineTo(8f)
                verticalLineToRelative(3f)
                close()
            }
        }.build()
        return _TextBold20!!
    }

@Suppress("ObjectPropertyName")
private var _TextBold20: ImageVector? = null
