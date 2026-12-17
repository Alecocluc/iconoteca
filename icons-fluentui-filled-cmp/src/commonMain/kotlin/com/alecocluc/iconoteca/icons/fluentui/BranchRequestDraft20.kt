package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BranchRequestDraft20: ImageVector
    get() {
        if (_BranchRequestDraft20 != null) {
            return _BranchRequestDraft20!!
        }
        _BranchRequestDraft20 = ImageVector.Builder(
            name = "BranchRequestDraft20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 7.96f)
                arcToRelative(3f, 3f, 0f, true, false, -1f, 0f)
                verticalLineToRelative(4.08f)
                arcToRelative(3f, 3f, 0f, true, false, 1f, 0f)
                verticalLineTo(7.96f)
                close()
                moveTo(18f, 15f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                close()
                moveToRelative(-1.75f, -6.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.5f, 0f)
                close()
                moveTo(15f, 5.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                close()
            }
        }.build()
        return _BranchRequestDraft20!!
    }

@Suppress("ObjectPropertyName")
private var _BranchRequestDraft20: ImageVector? = null
