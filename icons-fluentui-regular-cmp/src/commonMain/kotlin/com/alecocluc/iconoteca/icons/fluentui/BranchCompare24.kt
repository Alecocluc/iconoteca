package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BranchCompare24: ImageVector
    get() {
        if (_BranchCompare24 != null) {
            return _BranchCompare24!!
        }
        _BranchCompare24 = ImageVector.Builder(
            name = "BranchCompare24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 5.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3f, 3.46f)
                verticalLineTo(15f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(2.69f)
                lineToRelative(-0.97f, -0.97f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, -1.06f)
                lineToRelative(2.25f, 2.25f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(-2.25f, 2.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(0.97f, -0.97f)
                horizontalLineTo(9f)
                arcTo(4.5f, 4.5f, 0f, false, true, 4.5f, 15f)
                verticalLineTo(8.86f)
                arcTo(3.5f, 3.5f, 0f, true, true, 9f, 5.5f)
                close()
                moveToRelative(-1.5f, 0f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, 4f, 0f)
                close()
                moveToRelative(14.5f, 13f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -4f, -3.46f)
                verticalLineTo(9f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineToRelative(-1.94f)
                lineToRelative(0.97f, 0.97f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                lineToRelative(-2.25f, -2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                lineToRelative(2.25f, -2.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                lineToRelative(-0.97f, 0.97f)
                horizontalLineTo(15f)
                arcTo(4.5f, 4.5f, 0f, false, true, 19.5f, 9f)
                verticalLineToRelative(6.14f)
                arcTo(3.5f, 3.5f, 0f, false, true, 22f, 18.5f)
                close()
                moveToRelative(-1.5f, 0f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, 4f, 0f)
                close()
            }
        }.build()
        return _BranchCompare24!!
    }

@Suppress("ObjectPropertyName")
private var _BranchCompare24: ImageVector? = null
