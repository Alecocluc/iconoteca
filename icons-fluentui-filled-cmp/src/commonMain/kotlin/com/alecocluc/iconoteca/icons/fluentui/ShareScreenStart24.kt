package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShareScreenStart24: ImageVector
    get() {
        if (_ShareScreenStart24 != null) {
            return _ShareScreenStart24!!
        }
        _ShareScreenStart24 = ImageVector.Builder(
            name = "ShareScreenStart24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.25f, 4f)
                curveTo(3.01f, 4f, 2f, 5f, 2f, 6.25f)
                verticalLineToRelative(11.5f)
                curveTo(2f, 18.99f, 3f, 20f, 4.25f, 20f)
                horizontalLineToRelative(15.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(6.25f)
                curveTo(22f, 5.01f, 21f, 4f, 19.75f, 4f)
                horizontalLineTo(4.25f)
                close()
                moveToRelative(8.28f, 3.47f)
                lineToRelative(3.25f, 3.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineToRelative(-1.97f, -1.97f)
                verticalLineToRelative(6.44f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                verticalLineTo(9.81f)
                lineToRelative(-1.97f, 1.97f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(3.25f, -3.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, 0f)
                close()
            }
        }.build()
        return _ShareScreenStart24!!
    }

@Suppress("ObjectPropertyName")
private var _ShareScreenStart24: ImageVector? = null
