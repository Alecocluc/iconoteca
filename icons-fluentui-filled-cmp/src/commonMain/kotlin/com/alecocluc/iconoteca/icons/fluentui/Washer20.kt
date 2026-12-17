package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Washer20: ImageVector
    get() {
        if (_Washer20 != null) {
            return _Washer20!!
        }
        _Washer20 = ImageVector.Builder(
            name = "Washer20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.48f, 10.67f)
                curveToRelative(-0.17f, 0.08f, -0.33f, 0.17f, -0.48f, 0.26f)
                arcToRelative(3f, 3f, 0f, false, true, 5.85f, -0.88f)
                curveToRelative(-0.4f, 0.4f, -1.27f, 0.83f, -2.73f, 0.46f)
                arcToRelative(3.96f, 3.96f, 0f, false, false, -2.64f, 0.16f)
                close()
                moveTo(6f, 3f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(6f)
                close()
                moveToRelative(4f, 4f)
                arcToRelative(4f, 4f, 0f, false, true, 3.92f, 3.21f)
                lineToRelative(0.03f, 0.01f)
                lineToRelative(-0.02f, 0.04f)
                arcTo(4.01f, 4.01f, 0f, false, true, 10f, 15f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                close()
                moveTo(7.5f, 5.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveToRelative(3f, -0.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
            }
        }.build()
        return _Washer20!!
    }

@Suppress("ObjectPropertyName")
private var _Washer20: ImageVector? = null
