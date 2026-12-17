package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonPill24: ImageVector
    get() {
        if (_PersonPill24 != null) {
            return _PersonPill24!!
        }
        _PersonPill24 = ImageVector.Builder(
            name = "PersonPill24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.16f, 20.48f)
                curveToRelative(0.06f, 0.53f, 0.24f, 1.05f, 0.52f, 1.52f)
                curveToRelative(-2.99f, -0.06f, -5.26f, -0.97f, -6.78f, -2.74f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -0.9f, -2.43f)
                verticalLineToRelative(-0.58f)
                curveTo(4f, 15f, 5.01f, 14f, 6.25f, 14f)
                horizontalLineToRelative(9.28f)
                lineToRelative(-1.5f, 1.5f)
                horizontalLineTo(6.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(0.58f)
                curveToRelative(0f, 0.53f, 0.2f, 1.05f, 0.54f, 1.46f)
                curveToRelative(1.12f, 1.3f, 2.81f, 2.04f, 5.12f, 2.19f)
                close()
                moveTo(12f, 2f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, -10f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
                moveToRelative(10.03f, 9.47f)
                arcToRelative(2.87f, 2.87f, 0f, false, false, -4.06f, 0f)
                lineToRelative(-5f, 5f)
                arcToRelative(2.87f, 2.87f, 0f, false, false, 4.06f, 4.06f)
                lineToRelative(5f, -5f)
                arcToRelative(2.87f, 2.87f, 0f, false, false, 0f, -4.06f)
                close()
                moveToRelative(-3f, 1.06f)
                arcToRelative(1.37f, 1.37f, 0f, true, true, 1.94f, 1.94f)
                lineTo(19f, 17.94f)
                lineTo(17.06f, 16f)
                lineToRelative(1.97f, -1.97f)
                close()
                moveToRelative(-2f, 4.94f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(-1f, 1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -1.06f)
                lineToRelative(1f, -1f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                close()
            }
        }.build()
        return _PersonPill24!!
    }

@Suppress("ObjectPropertyName")
private var _PersonPill24: ImageVector? = null
