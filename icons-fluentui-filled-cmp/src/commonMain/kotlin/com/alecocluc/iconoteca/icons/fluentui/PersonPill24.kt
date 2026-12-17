package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonPill24: ImageVector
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
                moveTo(11.68f, 22f)
                curveToRelative(-0.9f, -1.5f, -0.7f, -3.45f, 0.58f, -4.74f)
                lineTo(15.53f, 14f)
                horizontalLineTo(6.25f)
                curveTo(5.01f, 14f, 4f, 15f, 4f, 16.25f)
                verticalLineToRelative(0.92f)
                curveToRelative(0f, 0.57f, 0.18f, 1.13f, 0.51f, 1.6f)
                curveToRelative(1.5f, 2.1f, 3.91f, 3.16f, 7.17f, 3.23f)
                close()
                moveTo(17f, 7f)
                arcTo(5f, 5f, 0f, true, false, 7f, 7f)
                arcToRelative(5f, 5f, 0f, false, false, 10f, 0f)
                close()
                moveToRelative(0.97f, 5.97f)
                arcToRelative(2.87f, 2.87f, 0f, false, true, 4.06f, 4.06f)
                lineToRelative(-5f, 5f)
                arcToRelative(2.87f, 2.87f, 0f, false, true, -4.06f, -4.06f)
                lineToRelative(5f, -5f)
                close()
                moveToRelative(3f, 1.06f)
                arcToRelative(1.37f, 1.37f, 0f, false, false, -1.94f, 0f)
                lineTo(17.06f, 16f)
                lineTo(19f, 17.94f)
                lineToRelative(1.97f, -1.97f)
                curveToRelative(0.54f, -0.54f, 0.54f, -1.4f, 0f, -1.94f)
                close()
                moveToRelative(-3.94f, 6f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineToRelative(-1f, 1f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(1f, -1f)
                close()
            }
        }.build()
        return _PersonPill24!!
    }

@Suppress("ObjectPropertyName")
private var _PersonPill24: ImageVector? = null
