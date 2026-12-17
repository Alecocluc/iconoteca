package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Person620: ImageVector
    get() {
        if (_Person620 != null) {
            return _Person620!!
        }
        _Person620 = ImageVector.Builder(
            name = "Person620",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 6f)
                arcToRelative(4f, 4f, 0f, true, true, 8f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
                moveToRelative(-3f, 7f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(9.05f)
                arcTo(3.49f, 3.49f, 0f, false, false, 13f, 13.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.37f, 0.06f, 0.73f, 0.16f, 1.06f)
                curveToRelative(-0.96f, 0.3f, -2.03f, 0.44f, -3.16f, 0.44f)
                arcToRelative(9.14f, 9.14f, 0f, false, true, -4.87f, -1.2f)
                arcTo(4.35f, 4.35f, 0f, false, true, 3f, 13f)
                close()
                moveToRelative(12f, 0.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.63f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.74f, -0.65f)
                arcTo(2.5f, 2.5f, 0f, false, false, 14f, 13.5f)
                verticalLineToRelative(3f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 1f, -2f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(1.5f, 4.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                close()
            }
        }.build()
        return _Person620!!
    }

@Suppress("ObjectPropertyName")
private var _Person620: ImageVector? = null
