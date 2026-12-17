package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WindowNewRotate18028: ImageVector
    get() {
        if (_WindowNewRotate18028 != null) {
            return _WindowNewRotate18028!!
        }
        _WindowNewRotate18028 = ImageVector.Builder(
            name = "WindowNewRotate18028",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.75f, 25f)
                arcTo(3.75f, 3.75f, 0f, false, true, 3f, 21.25f)
                verticalLineTo(9.75f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.06f, -3.69f)
                arcTo(3.75f, 3.75f, 0f, false, true, 9.75f, 3f)
                horizontalLineToRelative(9f)
                curveTo(22.2f, 3f, 25f, 5.8f, 25f, 9.25f)
                verticalLineToRelative(9f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.06f, 3.69f)
                arcTo(3.75f, 3.75f, 0f, false, true, 18.25f, 25f)
                horizontalLineTo(6.75f)
                close()
                moveTo(22f, 20.37f)
                curveToRelative(0.87f, -0.31f, 1.5f, -1.14f, 1.5f, -2.12f)
                verticalLineToRelative(-9f)
                arcToRelative(4.75f, 4.75f, 0f, false, false, -4.75f, -4.75f)
                horizontalLineToRelative(-9f)
                curveToRelative(-0.98f, 0f, -1.81f, 0.63f, -2.12f, 1.5f)
                horizontalLineToRelative(10.62f)
                arcTo(3.75f, 3.75f, 0f, false, true, 22f, 9.75f)
                verticalLineToRelative(10.62f)
                close()
                moveTo(14.75f, 20f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-4.19f)
                lineToRelative(6.22f, -6.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineTo(9.5f, 17.44f)
                verticalLineToRelative(-4.19f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(6f)
                close()
            }
        }.build()
        return _WindowNewRotate18028!!
    }

@Suppress("ObjectPropertyName")
private var _WindowNewRotate18028: ImageVector? = null
