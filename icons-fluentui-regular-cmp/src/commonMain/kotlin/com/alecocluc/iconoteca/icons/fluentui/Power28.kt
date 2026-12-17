package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Power28: ImageVector
    get() {
        if (_Power28 != null) {
            return _Power28!!
        }
        _Power28 = ImageVector.Builder(
            name = "Power28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.69f, 5.27f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.4f, 0.98f)
                arcToRelative(9.5f, 9.5f, 0f, true, false, 7.42f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.58f, -1.38f)
                arcToRelative(11f, 11f, 0f, true, true, -8.58f, 0f)
                curveToRelative(0.38f, -0.16f, 0.82f, 0.02f, 0.98f, 0.4f)
                close()
                moveTo(14f, 2f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-9.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
            }
        }.build()
        return _Power28!!
    }

@Suppress("ObjectPropertyName")
private var _Power28: ImageVector? = null
