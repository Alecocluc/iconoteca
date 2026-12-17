package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentLightning32: ImageVector
    get() {
        if (_DocumentLightning32 != null) {
            return _DocumentLightning32!!
        }
        _DocumentLightning32 = ImageVector.Builder(
            name = "DocumentLightning32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 2f)
                verticalLineToRelative(7f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(15f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(8.9f)
                lineToRelative(6.9f, -6.63f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -1.4f, -3.87f)
                lineToRelative(1.8f, -2.96f)
                arcToRelative(2f, 2f, 0f, false, false, -1.7f, -3.04f)
                horizontalLineTo(6.11f)
                curveToRelative(-0.4f, 0f, -0.78f, 0.1f, -1.12f, 0.26f)
                verticalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(9f)
                close()
                moveToRelative(2f, 0.12f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(6.88f)
                arcToRelative(3f, 3f, 0f, false, false, -0.76f, -1.3f)
                lineTo(20.3f, 2.89f)
                arcTo(3f, 3f, 0f, false, false, 19f, 2.12f)
                close()
                moveTo(6.12f, 15f)
                horizontalLineToRelative(8.38f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.43f, 0.76f)
                lineTo(11.75f, 21f)
                horizontalLineToRelative(2.49f)
                curveToRelative(0.67f, 0f, 1f, 0.82f, 0.52f, 1.29f)
                lineToRelative(-8.75f, 8.43f)
                curveToRelative(-0.76f, 0.73f, -1.98f, -0.06f, -1.64f, -1.05f)
                lineTo(6f, 25f)
                horizontalLineTo(1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.67f, -1.08f)
                lineToRelative(4.14f, -8.36f)
                arcToRelative(1f, 1f, 0f, false, true, 0.9f, -0.56f)
                close()
            }
        }.build()
        return _DocumentLightning32!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentLightning32: ImageVector? = null
