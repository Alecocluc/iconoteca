package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowSyncCircle24: ImageVector
    get() {
        if (_ArrowSyncCircle24 != null) {
            return _ArrowSyncCircle24!!
        }
        _ArrowSyncCircle24 = ImageVector.Builder(
            name = "ArrowSyncCircle24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 12f)
                arcToRelative(8.5f, 8.5f, 0f, true, true, 17f, 0f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, -17f, 0f)
                close()
                moveTo(12f, 2f)
                arcToRelative(10f, 10f, 0f, true, false, 0f, 20f)
                arcToRelative(10f, 10f, 0f, false, false, 0f, -20f)
                close()
                moveToRelative(5.5f, 6.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineTo(9f)
                arcToRelative(5f, 5f, 0f, false, false, -7.81f, -0.24f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.14f, 0.97f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 5.83f, 0.77f)
                horizontalLineToRelative(-1.41f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-3f)
                close()
                moveTo(7.25f, 16.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(8.84f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 5.83f, 0.77f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.14f, 0.97f)
                arcTo(5f, 5f, 0f, false, true, 8f, 15f)
                verticalLineToRelative(0.75f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                close()
            }
        }.build()
        return _ArrowSyncCircle24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSyncCircle24: ImageVector? = null
