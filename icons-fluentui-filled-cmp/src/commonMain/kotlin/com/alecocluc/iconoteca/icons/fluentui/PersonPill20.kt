package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonPill20: ImageVector
    get() {
        if (_PersonPill20 != null) {
            return _PersonPill20!!
        }
        _PersonPill20 = ImageVector.Builder(
            name = "PersonPill20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(2.88f, 9f)
                lineToRelative(-2.94f, 2.94f)
                arcToRelative(3.62f, 3.62f, 0f, false, false, -0.75f, 4.03f)
                arcToRelative(8.59f, 8.59f, 0f, false, true, -4.06f, -1.17f)
                arcTo(4.35f, 4.35f, 0f, false, true, 3f, 13f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(7.88f)
                close()
                moveToRelative(5.47f, -0.35f)
                arcToRelative(2.62f, 2.62f, 0f, false, false, -3.7f, 0f)
                lineToRelative(-4f, 4f)
                arcToRelative(2.62f, 2.62f, 0f, false, false, 3.7f, 3.7f)
                lineToRelative(4f, -4f)
                arcToRelative(2.62f, 2.62f, 0f, false, false, 0f, -3.7f)
                close()
                moveToRelative(-3f, 0.7f)
                arcToRelative(1.62f, 1.62f, 0f, true, true, 2.3f, 2.3f)
                lineTo(16f, 15.29f)
                lineTo(13.7f, 13f)
                lineToRelative(1.65f, -1.65f)
                close()
                moveToRelative(-1.5f, 4.3f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-1f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(1f, -1f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                close()
            }
        }.build()
        return _PersonPill20!!
    }

@Suppress("ObjectPropertyName")
private var _PersonPill20: ImageVector? = null
