package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LinkMultiple24: ImageVector
    get() {
        if (_LinkMultiple24 != null) {
            return _LinkMultiple24!!
        }
        _LinkMultiple24 = ImageVector.Builder(
            name = "LinkMultiple24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.25f, 4f)
                arcToRelative(5.25f, 5.25f, 0f, false, false, -1.7f, 10.22f)
                curveToRelative(0.06f, -0.51f, 0.18f, -1f, 0.35f, -1.47f)
                arcTo(3.75f, 3.75f, 0f, false, true, 6.25f, 5.5f)
                horizontalLineToRelative(6.5f)
                arcToRelative(3.75f, 3.75f, 0f, true, true, 0f, 7.5f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(1f)
                arcToRelative(5.25f, 5.25f, 0f, true, false, 0f, -10.5f)
                horizontalLineToRelative(-6.5f)
                close()
                moveToRelative(13.14f, 6.2f)
                curveToRelative(-0.1f, 0.5f, -0.24f, 0.98f, -0.44f, 1.43f)
                arcTo(3.5f, 3.5f, 0f, false, true, 18f, 18.5f)
                horizontalLineToRelative(-7f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 0f, -7f)
                horizontalLineToRelative(1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(11f)
                arcToRelative(5f, 5f, 0f, false, false, 0f, 10f)
                horizontalLineToRelative(7f)
                arcToRelative(5f, 5f, 0f, false, false, 1.4f, -9.8f)
                close()
            }
        }.build()
        return _LinkMultiple24!!
    }

@Suppress("ObjectPropertyName")
private var _LinkMultiple24: ImageVector? = null
