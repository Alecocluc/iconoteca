package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Broom28: ImageVector
    get() {
        if (_Broom28 != null) {
            return _Broom28!!
        }
        _Broom28 = ImageVector.Builder(
            name = "Broom28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(25.78f, 2.22f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(-8.26f, 8.26f)
                arcToRelative(6.75f, 6.75f, 0f, false, true, -0.5f, 8.98f)
                lineToRelative(-0.21f, 0.22f)
                lineToRelative(-9.56f, -9.55f)
                lineToRelative(0.23f, -0.22f)
                arcToRelative(6.75f, 6.75f, 0f, false, true, 8.98f, -0.5f)
                lineToRelative(8.26f, -8.25f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                close()
                moveTo(6.05f, 12.11f)
                lineToRelative(-3.7f, 2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.13f, 1.17f)
                lineToRelative(10.25f, 10.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.17f, -0.14f)
                lineToRelative(2.25f, -3.69f)
                lineToRelative(-9.84f, -9.84f)
                close()
            }
        }.build()
        return _Broom28!!
    }

@Suppress("ObjectPropertyName")
private var _Broom28: ImageVector? = null
