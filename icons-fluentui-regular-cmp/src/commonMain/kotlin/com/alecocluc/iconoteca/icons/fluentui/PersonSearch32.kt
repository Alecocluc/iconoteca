package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonSearch32: ImageVector
    get() {
        if (_PersonSearch32 != null) {
            return _PersonSearch32!!
        }
        _PersonSearch32 = ImageVector.Builder(
            name = "PersonSearch32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(25f, 9f)
                arcToRelative(7f, 7f, 0f, true, true, -14f, 0f)
                arcToRelative(7f, 7f, 0f, false, true, 14f, 0f)
                close()
                moveToRelative(-2f, 0f)
                arcToRelative(5f, 5f, 0f, true, false, -10f, 0f)
                arcToRelative(5f, 5f, 0f, false, false, 10f, 0f)
                close()
                moveToRelative(-5f, 21f)
                curveToRelative(-0.34f, 0f, -0.67f, 0f, -1f, -0.03f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -0.73f, -1.74f)
                lineToRelative(-0.37f, -0.37f)
                curveToRelative(0.68f, 0.1f, 1.38f, 0.14f, 2.1f, 0.14f)
                curveToRelative(2.88f, 0f, 5.43f, -0.74f, 7.24f, -1.9f)
                curveTo(27.06f, 24.96f, 28f, 23.48f, 28f, 22f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(14.07f)
                arcTo(7.48f, 7.48f, 0f, false, false, 13f, 18f)
                horizontalLineToRelative(13.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 3.5f, 3.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 2.4f, -1.52f, 4.42f, -3.68f, 5.8f)
                arcTo(15.67f, 15.67f, 0f, false, true, 18f, 30f)
                close()
                moveTo(7f, 28.5f)
                curveToRelative(1.3f, 0f, 2.5f, -0.41f, 3.48f, -1.1f)
                lineToRelative(3.31f, 3.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, -1.4f)
                lineToRelative(-3.32f, -3.32f)
                arcTo(6f, 6f, 0f, true, false, 7f, 28.5f)
                close()
                moveToRelative(0f, -2f)
                arcToRelative(4f, 4f, 0f, true, true, 0f, -8f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                close()
            }
        }.build()
        return _PersonSearch32!!
    }

@Suppress("ObjectPropertyName")
private var _PersonSearch32: ImageVector? = null
