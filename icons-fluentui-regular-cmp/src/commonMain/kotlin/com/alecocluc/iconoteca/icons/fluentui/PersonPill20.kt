package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonPill20: ImageVector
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
                moveTo(7f, 6f)
                arcToRelative(3f, 3f, 0f, true, true, 6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, -6f, 0f)
                close()
                moveToRelative(5.88f, 5f)
                horizontalLineTo(5f)
                arcTo(2f, 2f, 0f, false, false, 3f, 13f)
                curveToRelative(0f, 1.7f, 0.83f, 2.97f, 2.13f, 3.8f)
                curveToRelative(1.1f, 0.7f, 2.52f, 1.08f, 4.06f, 1.17f)
                arcToRelative(3.61f, 3.61f, 0f, false, true, -0.28f, -1.02f)
                arcToRelative(7.35f, 7.35f, 0f, false, true, -3.24f, -1f)
                arcTo(3.36f, 3.36f, 0f, false, true, 4f, 13f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(6.88f)
                lineToRelative(1f, -1f)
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
