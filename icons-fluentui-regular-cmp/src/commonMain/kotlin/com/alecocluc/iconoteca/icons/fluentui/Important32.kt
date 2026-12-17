package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Important32: ImageVector
    get() {
        if (_Important32 != null) {
            return _Important32!!
        }
        _Important32 = ImageVector.Builder(
            name = "Important32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 8f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                curveToRelative(0f, 1.45f, -0.42f, 3.35f, -1.05f, 5.32f)
                arcToRelative(51.43f, 51.43f, 0f, false, true, -1.94f, 5.06f)
                curveToRelative(-0.16f, 0.36f, -0.53f, 0.62f, -1.01f, 0.62f)
                reflectiveCurveToRelative(-0.85f, -0.26f, -1.01f, -0.62f)
                arcToRelative(51.43f, 51.43f, 0f, false, true, -1.94f, -5.06f)
                arcTo(19.02f, 19.02f, 0f, false, true, 12f, 8f)
                close()
                moveToRelative(4f, -6f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                curveToRelative(0f, 3.52f, 1.99f, 8.54f, 3.16f, 11.19f)
                arcTo(3.08f, 3.08f, 0f, false, false, 16f, 21f)
                curveToRelative(1.23f, 0f, 2.35f, -0.69f, 2.84f, -1.81f)
                curveTo(20.01f, 16.54f, 22f, 11.52f, 22f, 8f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, -6f)
                close()
                moveToRelative(1.5f, 24.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0f)
                close()
                moveToRelative(2f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 7f, 0f)
                close()
            }
        }.build()
        return _Important32!!
    }

@Suppress("ObjectPropertyName")
private var _Important32: ImageVector? = null
