package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CircleImage28: ImageVector
    get() {
        if (_CircleImage28 != null) {
            return _CircleImage28!!
        }
        _CircleImage28 = ImageVector.Builder(
            name = "CircleImage28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.3f, 19.77f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 0f)
                lineToRelative(4.76f, 4.75f)
                curveToRelative(-0.5f, 0.3f, -1.08f, 0.48f, -1.71f, 0.48f)
                horizontalLineToRelative(-7.5f)
                curveToRelative(-0.63f, 0f, -1.21f, -0.18f, -1.7f, -0.48f)
                lineToRelative(4.74f, -4.75f)
                close()
                moveTo(21.74f, 11f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.63f, -0.18f, 1.21f, -0.48f, 1.7f)
                lineToRelative(-4.75f, -4.74f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -3.54f, 0f)
                lineToRelative(-4.75f, 4.75f)
                curveToRelative(-0.3f, -0.5f, -0.48f, -1.08f, -0.48f, -1.71f)
                verticalLineToRelative(-7.5f)
                curveToRelative(0f, -1.8f, 1.46f, -3.25f, 3.25f, -3.25f)
                horizontalLineToRelative(7.5f)
                close()
                moveTo(11f, 2f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                horizontalLineToRelative(-4.75f)
                arcTo(4.25f, 4.25f, 0f, false, false, 10f, 14.25f)
                verticalLineToRelative(3.69f)
                arcTo(8f, 8f, 0f, false, true, 11f, 2f)
                close()
                moveToRelative(9.5f, 12f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
            }
        }.build()
        return _CircleImage28!!
    }

@Suppress("ObjectPropertyName")
private var _CircleImage28: ImageVector? = null
