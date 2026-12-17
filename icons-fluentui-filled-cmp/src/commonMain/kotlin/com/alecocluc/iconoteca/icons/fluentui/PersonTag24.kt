package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonTag24: ImageVector
    get() {
        if (_PersonTag24 != null) {
            return _PersonTag24!!
        }
        _PersonTag24 = ImageVector.Builder(
            name = "PersonTag24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 14f)
                verticalLineToRelative(2.94f)
                arcToRelative(3f, 3f, 0f, false, false, 0.86f, 2.1f)
                lineToRelative(2.26f, 2.29f)
                curveToRelative(-1.18f, 0.45f, -2.56f, 0.67f, -4.12f, 0.67f)
                curveToRelative(-3.42f, 0f, -5.94f, -1.07f, -7.49f, -3.24f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -0.5f, -1.6f)
                verticalLineToRelative(-0.91f)
                curveTo(2f, 15f, 3f, 14f, 4.24f, 14f)
                horizontalLineTo(11f)
                close()
                moveToRelative(4f, -7f)
                arcTo(5f, 5f, 0f, true, false, 5f, 7f)
                arcToRelative(5f, 5f, 0f, false, false, 10f, 0f)
                close()
                moveToRelative(1.57f, 15.4f)
                lineToRelative(-4f, -4.07f)
                arcToRelative(2f, 2f, 0f, false, true, -0.57f, -1.4f)
                verticalLineTo(14f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(2.92f)
                arcToRelative(2f, 2f, 0f, false, true, 1.4f, 0.58f)
                lineToRelative(4.08f, 4.01f)
                arcToRelative(2f, 2f, 0f, false, true, 0.02f, 2.83f)
                lineToRelative(-3f, 3f)
                arcToRelative(2f, 2f, 0f, false, true, -2.85f, -0.02f)
                close()
                moveTo(15f, 16f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
            }
        }.build()
        return _PersonTag24!!
    }

@Suppress("ObjectPropertyName")
private var _PersonTag24: ImageVector? = null
