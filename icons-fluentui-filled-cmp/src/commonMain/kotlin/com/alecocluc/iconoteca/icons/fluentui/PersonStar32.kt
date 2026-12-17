package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonStar32: ImageVector
    get() {
        if (_PersonStar32 != null) {
            return _PersonStar32!!
        }
        _PersonStar32 = ImageVector.Builder(
            name = "PersonStar32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 16f)
                arcToRelative(7f, 7f, 0f, true, false, 0f, -14f)
                arcToRelative(7f, 7f, 0f, false, false, 0f, 14f)
                close()
                moveToRelative(-8.5f, 2f)
                arcTo(3.5f, 3.5f, 0f, false, false, 3f, 21.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 2.4f, 1.52f, 4.42f, 3.68f, 5.8f)
                arcTo(15.67f, 15.67f, 0f, false, false, 15f, 30f)
                curveToRelative(0.74f, 0f, 1.47f, -0.04f, 2.19f, -0.13f)
                arcTo(8.98f, 8.98f, 0f, false, true, 15.52f, 18f)
                horizontalLineTo(6.5f)
                close()
                moveToRelative(24f, 5f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, -15f, 0f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 15f, 0f)
                close()
                moveToRelative(-8.21f, -4.86f)
                lineToRelative(-0.94f, 2.83f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.43f, 1.36f)
                lineToRelative(2.4f, 1.7f)
                lineToRelative(-0.92f, 2.8f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.14f, 0.84f)
                lineTo(23f, 25.93f)
                lineToRelative(2.46f, 1.74f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.14f, -0.84f)
                lineToRelative(-0.93f, -2.8f)
                lineToRelative(2.41f, -1.7f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.43f, -1.36f)
                horizontalLineToRelative(-3f)
                lineToRelative(-0.94f, -2.83f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.42f, 0f)
                close()
            }
        }.build()
        return _PersonStar32!!
    }

@Suppress("ObjectPropertyName")
private var _PersonStar32: ImageVector? = null
