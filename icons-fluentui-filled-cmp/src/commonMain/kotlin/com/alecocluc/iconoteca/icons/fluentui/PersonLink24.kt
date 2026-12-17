package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonLink24: ImageVector
    get() {
        if (_PersonLink24 != null) {
            return _PersonLink24!!
        }
        _PersonLink24 = ImageVector.Builder(
            name = "PersonLink24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.75f, 14f)
                curveToRelative(0.78f, 0f, 1.47f, 0.4f, 1.88f, 1f)
                horizontalLineToRelative(-2.88f)
                arcToRelative(4.75f, 4.75f, 0f, false, false, -4.19f, 6.99f)
                lineTo(11f, 22f)
                curveToRelative(-3.42f, 0f, -5.94f, -1.07f, -7.49f, -3.24f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -0.5f, -1.6f)
                verticalLineToRelative(-0.91f)
                curveTo(3f, 15f, 4f, 14f, 5.24f, 14f)
                horizontalLineToRelative(11.5f)
                close()
                moveTo(11f, 2f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, -10f)
                close()
                moveToRelative(12f, 17.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 19.25f, 16f)
                horizontalLineToRelative(-0.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.1f, 1.5f)
                horizontalLineToRelative(0.15f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -0.15f, 4.5f)
                lineToRelative(-0.1f, 0.01f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.1f, 1.5f)
                verticalLineToRelative(-0.01f)
                horizontalLineToRelative(0.2f)
                arcTo(3.75f, 3.75f, 0f, false, false, 23f, 19.74f)
                close()
                moveToRelative(-6.5f, -3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-0.2f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 0.2f, 7.5f)
                horizontalLineToRelative(0.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.1f, -1.5f)
                horizontalLineToRelative(-0.15f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 0.15f, -4.5f)
                horizontalLineToRelative(0.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.65f, -0.75f)
                close()
                moveToRelative(3.5f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-3.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.1f, 1.5f)
                horizontalLineToRelative(3.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.65f, -0.75f)
                close()
            }
        }.build()
        return _PersonLink24!!
    }

@Suppress("ObjectPropertyName")
private var _PersonLink24: ImageVector? = null
